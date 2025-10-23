<template>
  <div class="chat-container">
    <div class="chat-header">
      <h2>智慧助手</h2>
      <p>基于智谱AI的智能对话助手</p>
      <el-button @click="testConnection" size="small" type="success">测试连接</el-button>
    </div>

    <div class="chat-main">
      <!-- 消息显示区域 -->
      <div class="messages-container" ref="messagesContainer">
        <div
            v-for="(message, index) in messages"
            :key="index"
            :class="['message', message.type]"
        >
          <div class="message-content">
            {{ message.content }}
          </div>
          <div class="message-time">
            {{ message.time }}
          </div>
        </div>

        <!-- 加载状态 -->
        <div v-if="loading" class="message ai loading">
          <div class="message-content">
            <span class="typing-animation">思考中...</span>
          </div>
        </div>
      </div>

      <!-- 输入区域 -->
      <div class="input-container">
        <el-input
            v-model="inputMessage"
            type="textarea"
            :rows="3"
            placeholder="请输入您的问题..."
            @keydown.enter.prevent="sendMessage"
            :disabled="loading"
        ></el-input>
        <div class="input-actions">
          <el-button
              type="primary"
              @click="sendMessage"
              :loading="loading"
              :disabled="!inputMessage.trim()"
          >
            发送
          </el-button>
          <el-button @click="clearMessages" :disabled="loading">
            清空对话
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, nextTick } from 'vue'
import { ElMessage } from 'element-plus'

// 消息接口
interface ChatMessage {
  type: 'user' | 'ai'
  content: string
  time: string
}

// 响应式数据
const inputMessage = ref('')
const messages = ref<ChatMessage[]>([])
const loading = ref(false)
const messagesContainer = ref<HTMLElement>()

// 后端基础URL - 直接使用完整路径
const API_BASE_URL = 'http://localhost:9090'

// 格式化时间
const formatTime = () => {
  return new Date().toLocaleTimeString('zh-CN', {
    hour: '2-digit',
    minute: '2-digit'
  })
}

// 测试连接
const testConnection = async () => {
  try {
    ElMessage.info('正在测试后端连接...')
    const response = await fetch(`${API_BASE_URL}/chat/ai/generate?message=测试连接`)

    if (!response.ok) {
      throw new Error(`HTTP错误: ${response.status}`)
    }

    const data = await response.json()
    ElMessage.success(`连接成功！`)
    console.log('测试连接响应:', data)
  } catch (error) {
    console.error('连接测试失败:', error)
    ElMessage.error(`连接失败: ${error}`)
  }
}

// 发送消息
const sendMessage = async () => {
  if (!inputMessage.value.trim() || loading.value) return

  const userMessage = inputMessage.value.trim()
  inputMessage.value = ''

  // 添加用户消息
  messages.value.push({
    type: 'user',
    content: userMessage,
    time: formatTime()
  })

  loading.value = true

  try {
    console.log('发送消息:', userMessage)

    // 使用完整URL直接请求后端
    const response = await fetch(`${API_BASE_URL}/chat/ai/generate?message=${encodeURIComponent(userMessage)}`)

    console.log('响应状态:', response.status, response.statusText)

    if (!response.ok) {
      // 尝试读取错误信息
      const errorText = await response.text()
      throw new Error(`HTTP ${response.status}: ${errorText}`)
    }

    const data = await response.json()
    console.log('AI响应数据:', data)

    // 根据实际响应结构调整 - 后端返回的是 {generation: "内容"} 格式
    let aiResponse = ''
    if (data && data.generation) {
      aiResponse = data.generation
    } else if (data && data.data && data.data.generation) {
      // 如果后端使用了Result包装
      aiResponse = data.data.generation
    } else {
      aiResponse = '收到响应但格式未知: ' + JSON.stringify(data)
    }

    // 添加AI回复
    messages.value.push({
      type: 'ai',
      content: aiResponse,
      time: formatTime()
    })

  } catch (error: any) {
    console.error('AI对话错误详情:', error)

    let errorMsg = '对话失败，请稍后重试'
    if (error.message) {
      errorMsg = error.message
    }

    ElMessage.error(errorMsg)

    messages.value.push({
      type: 'ai',
      content: `抱歉，服务暂时不可用。错误信息: ${errorMsg}`,
      time: formatTime()
    })
  } finally {
    loading.value = false
    // 滚动到底部
    await nextTick()
    scrollToBottom()
  }
}

// 清空对话
const clearMessages = () => {
  messages.value = []
}

// 滚动到底部
const scrollToBottom = () => {
  if (messagesContainer.value) {
    messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight
  }
}

// 组件挂载时滚动到底部
onMounted(() => {
  scrollToBottom()
  // 自动测试连接
  setTimeout(() => {
    testConnection()
  }, 1000)
})
</script>

<style scoped>
.chat-container {
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: #f5f5f5;
}

.chat-header {
  background: #fff;
  padding: 20px;
  border-bottom: 1px solid #e0e0e0;
  text-align: center;
}

.chat-header h2 {
  margin: 0;
  color: #333;
}

.chat-header p {
  margin: 5px 0 0;
  color: #666;
  font-size: 14px;
}

.chat-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  max-width: 800px;
  margin: 0 auto;
  width: 100%;
  padding: 20px;
}

.messages-container {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  margin-bottom: 20px;
  max-height: 60vh;
}

.message {
  margin-bottom: 20px;
  display: flex;
  flex-direction: column;
}

.message.user {
  align-items: flex-end;
}

.message.ai {
  align-items: flex-start;
}

.message-content {
  max-width: 70%;
  padding: 12px 16px;
  border-radius: 8px;
  word-wrap: break-word;
}

.message.user .message-content {
  background: #409eff;
  color: white;
}

.message.ai .message-content {
  background: #f0f0f0;
  color: #333;
  border: 1px solid #e0e0e0;
}

.message-time {
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}

.input-container {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  border: 1px solid #e0e0e0;
}

.input-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 10px;
}

.typing-animation {
  display: inline-block;
}

.typing-animation::after {
  content: '...';
  animation: typing 1.5s infinite;
}

@keyframes typing {
  0%, 20% { content: '.'; }
  40% { content: '..'; }
  60%, 100% { content: '...'; }
}
</style>