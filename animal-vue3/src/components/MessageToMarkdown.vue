<template>
  <div class="markdown-message">
    <div v-if="loading" class="loading-indicator">
      <slot name="loading">Loading...</slot>
    </div>
    <div
        v-else
        class="markdown-content"
        v-html="compiledMarkdown"
    ></div>
  </div>
</template>

<script setup>
import {ref, computed, watch, onMounted, nextTick} from 'vue';
import { marked } from 'marked';
import hljs from 'highlight.js';
import DOMPurify from 'dompurify';
import 'highlight.js/styles/github-dark.css';

const props = defineProps({
  // 原始消息内容
  message: {
    type: String,
    default: ''
  },
  // 是否显示加载状态
  loading: {
    type: Boolean,
    default: false
  },
  // 是否自动高亮代码
  highlightCode: {
    type: Boolean,
    default: true
  },
  // 自定义marked配置
  markedOptions: {
    type: Object,
    default: () => ({})
  }
});

// 初始化marked配置
marked.setOptions({
  highlight: (code, lang) => {
    if (!props.highlightCode) return code;
    const language = hljs.getLanguage(lang) ? lang : 'plaintext';
    return hljs.highlight(code, { language }).value;
  },
  breaks: true,
  gfm: true,
  ...props.markedOptions
});

// 配置 DOMPurify 允许代码高亮所需的 class
DOMPurify.addHook('afterSanitizeAttributes', function(node) {
  if (node.tagName === 'CODE') {
    node.setAttribute('class', 'hljs');
  }
  if (node.tagName === 'PRE') {
    node.setAttribute('class', 'hljs');
  }
});
// 处理Markdown转换
const compiledMarkdown = computed(() => {
  if (!props.message) return '';

  // 安全过滤
  return DOMPurify.sanitize(marked(props.message));

});

// 高亮代码块
const highlightCodeBlocks = () => {
  if (!props.highlightCode) return;

  nextTick(() => {
    document.querySelectorAll('pre code').forEach((block) => {
      hljs.highlightElement(block);
    });
  });
};

// 监听消息变化重新高亮代码
watch(() => props.message, () => {
  nextTick(()=>{
    highlightCodeBlocks();
  })
});

// 组件挂载时高亮初始代码
onMounted(() => {
  highlightCodeBlocks();
});
</script>

<style scoped>
.markdown-message {
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
  line-height: 1.6;
}

.loading-indicator {
  padding: 1rem;
  text-align: center;
  color: #666;
}

.markdown-content {
  overflow-wrap: break-word;
}

/* Markdown 内容样式 */
.markdown-content :deep(h1) {
  padding-bottom: 0.3em;
  font-size: 2em;
  border-bottom: 1px solid #eaecef;
  margin-top: 24px;
  margin-bottom: 16px;
}

.markdown-content :deep(h2) {
  padding-bottom: 0.3em;
  font-size: 1.5em;
  border-bottom: 1px solid #eaecef;
  margin-top: 24px;
  margin-bottom: 16px;
}

.markdown-content :deep(h3) {
  font-size: 1.25em;
  margin-top: 24px;
  margin-bottom: 16px;
}

.markdown-content :deep(p) {
  margin-top: 0;
  margin-bottom: 16px;
}

.markdown-content :deep(a) {
  color: #0366d6;
  text-decoration: none;
}

.markdown-content :deep(a:hover) {
  text-decoration: underline;
}

.markdown-content :deep(img) {
  max-width: 100%;
  box-sizing: border-box;
  background-color: #fff;
  border-radius: 4px;
  border: 1px solid #ddd;
  padding: 4px;
  margin: 8px 0;
}

.markdown-content :deep(code) {
  padding: 0.2em 0.4em;
  margin: 0;
  font-size: 85%;
  background-color: #292D3E;
  border-radius: 3px;
  font-family: ui-monospace, SFMono-Regular, SF Mono, Menlo, Consolas, Liberation Mono, monospace;
}

.markdown-content :deep(pre) {
  background-color: #292D3E;
  border-radius: 6px;
  padding: 16px;
  overflow: auto;
  line-height: 1.45;
  margin-bottom: 16px;
}

.markdown-content :deep(pre code) {
  background-color: transparent;
  padding: 0;
  border-radius: 0;
  font-size: 100%;
  /*color: #c0bebe;*/
}

.markdown-content :deep(blockquote) {
  padding: 0 1em;
  color: #6a737d;
  border-left: 0.25em solid #dfe2e5;
  margin: 0 0 16px 0;
}

.markdown-content :deep(table) {
  border-collapse: collapse;
  width: 100%;
  margin-bottom: 16px;
  display: block;
  overflow-x: auto;
}

.markdown-content :deep(th),
.markdown-content :deep(td) {
  padding: 6px 13px;
  border: 1px solid #dfe2e5;
}

.markdown-content :deep(tr) {
  background-color: #fff;
  border-top: 1px solid #c6cbd1;
}

.markdown-content :deep(tr:nth-child(2n)) {
  background-color: #f6f8fa;
}

.markdown-content :deep(ul),
.markdown-content :deep(ol) {
  padding-left: 2em;
  margin-bottom: 16px;
}

.markdown-content :deep(li) {
  margin-bottom: 0.25em;
}

.markdown-content :deep(.emoji) {
  height: 1em;
  width: 1em;
  vertical-align: -0.15em;
}
</style>