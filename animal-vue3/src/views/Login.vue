<!-- ts 动作语法部分 -->
<script setup lang="ts">
import {computed, onMounted, reactive, ref, watch} from 'vue'
import type { ComponentSize, FormInstance, FormRules } from 'element-plus'
import {useRouter} from "vue-router";
const router = useRouter()
import {ElMessage} from "element-plus";
import {sendCode,login} from "@/api/user";
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
const store = useAnimalStore()
const {user} = storeToRefs(store)
interface RuleForm {
  email: string,
  code: string
}
const ruleFormRef = ref<FormInstance>()
const ruleForm = ref<RuleForm>({
  email: '',
  code: ''

})
const rules = reactive<FormRules<RuleForm>>({
  email: [
    {required: true, message: '请输入邮箱账号', trigger: 'blur'},
  ],
  code: [
    {required: true, message: '请输入验证码', trigger: 'blur'},
  ]
})
const checked = ref(false)
/********* 倒计时 **********/
const codeFlag = ref(true)
const interval = ref(0)
const getCode = ()=>{
  if(ruleForm.value.email){
    codeFlag.value = false
    timeout()
    //发送验证码到指定邮箱
    sendCode(emailInfo.value).then(res=>{//res.data == 礼品盒 == JsonResponse
      redisKey.value = res.data.data
    })
  }else{
    ElMessage.error("滚去写邮箱")
  }

}
const time = ref(60)
const timeout = ()=>{
  interval.value = setInterval(()=>{
    if(time.value > 0){
      time.value --
    }else {
      codeFlag.value = true
      time.value = 60
      //清空定时器
      clearInterval(interval.value)
    }
  },1000)
}
const redisKey = ref('')
const emailInfo = ref('')
watch(ruleForm.value,()=>{
  emailInfo.value = ruleForm.value.email + "@qq.com"
})

const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate((valid, fields) => {
    if (valid) {
      login(redisKey.value,ruleForm.value.code,emailInfo.value).then(res=>{
        if(res.data.code == 200){
          //存储用户信息
          user.value = res.data.data
          //进入主界面
          ElMessage.success("登陆成功")
          if(res.data.data.role != 1 ){
            router.push("/manager/layout")
          } else{
            router.push("/home")
          }

        }else{
          ElMessage.error(res.data.data)
        }
      })
    } else {
      console.log('error submit!', fields)
    }
  })
}
onMounted(()=>{
  setTimeout(() => {
    window.L2Dwidget.init({
      pluginRootPath: 'static/live2dw/',
      pluginJsPath: 'lib/',

      pluginModelPath: 'live2d-widget-model-haru_2/assets/',
      tagMode: false,
      debug: false,
      model: { jsonPath: 'static/live2dw/live2d-widget-model-tororo/assets/tororo.model.json' },
      display: { position: 'left', width: 200, height: 350 },
      mobile: { show: true },
      log: false
    })
  }, 1000)
})
</script>
<!-- 写页面元素的地方 -->
<template>
  <div class="login">
    <div class="header">
      <div class="header-left">
        <div><img width="240px" src="../assets/headerLog.png"></div>
        <div class="line-out">
          <div class="line"></div>
          <div style="color: gray">让用户使用起来更加便捷</div>
        </div>
      </div>
      <div class="header-right">
        <div>帮助</div>
        <div>反馈</div>
        <div>修复公示</div>
      </div>
    </div>
    <div class="main">
      <div style="margin-top: 30px">
        <div class="hz-out">
          <div>
            <span class="hz">好又多</span>
            <span class="hz-right">智能动物园</span>
          </div>
          <div class="hz-bottom">简化工作流程，做事效率倍增</div>
        </div>
        <div class="avatar" style="margin-top: 60px">
          <img src="../assets/img.png">
        </div>
      </div>
      <div class="main-right">
        <el-card  style="width: 380px;height: 450px;position: relative">
          <div class="login-card">
            <div class="login-title">邮箱登录</div>
            <el-form
                ref="ruleFormRef"
                style="width: 100%"
                :model="ruleForm"
                :rules="rules"
                label-width="auto"
                class="demo-ruleForm"

            >
              <el-form-item  prop="email">
                <div class="email-out">
                  <el-input placeholder="请输入QQ邮箱账号" v-model="ruleForm.email" />
                  <div class="qq-end">@qq.com</div>
                </div>
              </el-form-item>
              <el-form-item  prop="code">
                <div class="email-out">
                  <el-input placeholder="请输入验证码" v-model="ruleForm.code" />
                  <div @click="getCode" v-if="codeFlag" style="cursor: pointer" class="qq-end">获取验证码</div>
                  <div v-else style="cursor: pointer" class="qq-end">{{time}}s</div>

                </div>
              </el-form-item>
              <el-form-item>
<!--                <div class="tips-out">
                  <el-checkbox label="30天内免登录" v-model="checked"  size="large" />
                  <el-button style="color: gray" type="text">忘记密码</el-button>
                </div>-->
              </el-form-item>
              <el-form-item>
                <el-button @click="submitForm(ruleFormRef)"  style="width: 100%;height: 40px" type="primary">登 录</el-button>
              </el-form-item>

            </el-form>
<!--            <div class="reg-items">-->
<!--              <div>注册账号</div>-->

<!--            </div>-->
          </div>
            <el-checkbox style="position: absolute;left: 50px;bottom:15px"></el-checkbox>
            <div class="bottom-tip">阅读并接受 《服务条款》和 《隐私政策》</div>

        </el-card>
      </div>
    </div>
    <div class="bottom">
      <div>ICP备案 粤B2-20090191-18 公安 粤公网安备 44010602006299增值电信业务许可证 粤B2-20090191 B2-20090058</div>
    </div>
  </div>
</template>

<!-- 页面样式 -->
<!-- 此属性能防止本页面中的样式会影响其他页面的样式(不绝对) -->
<style scoped>
.login {
  height: 100%;
  background-color: #E4EBFF;
  display: flex;
  /* 改变布局排列方向  column 默认上下排列*/
  flex-direction: column;
}

.header-left {
  /* 开启弹性布局 */
  display: flex;
  /* 垂直居中 */
  align-items: center;
}

.line {
  width: 1px;
  height: 20px;
  background-color: lightgray;
  margin-right: 10px;
  margin-left: -20px;
}

.line-out {
  display: flex;
  align-items: center;
  margin-left: 20px;
}

.header {
  display: flex;
  /* 水平方向的对齐方式 space-between均分排列 */
  justify-content: space-between;
}

.header-right {
  display: flex;
  align-items: center;
}

.header-right div {
  margin: 0 10px;
  font-size: 13px;
  color: gray;
}

.main {
  /* 开启弹性布局以后 flex:1表示自动填充剩余的空间大小 */
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
}

.bottom {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 20px;
  font-size: 13px;
}

.hz {
  color: #A874FC;
  font-size: 35px;
  font-weight: 600;
}

.hz-right {
  color: black;
  font-size: 35px;
  font-weight: 600;
}

.hz-bottom {
  color: black;
  font-size: 21px;
}

.avatar {
  width: 350px;
  height: 350px;
  border-radius: 200px;
  overflow: hidden;
  position: relative;
}

.avatar::after { /* 【主要代码】 */
  position: absolute;
  content: '';
  width: 100%;
  height: 100%;
  top: 0;
  left: 0;
  border-radius: 200px; /* 避免四个角没有阴影 */
  box-shadow: 0 0 50px 30px #E4EBFF inset; /* 【主要代码】 */
}

.avatar img {
  width: 100%;
  height: 100%;
}
.hz-out{
  display: flex;
  flex-direction: column;
  align-items: center;
}
.main-right{
  margin-left: 200px;
}
.login-card{
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 100%;
}
.login-title{
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 30px;
}
:deep(.el-input__inner){
  height: 40px;
}
.email-out{
  width: 100%;
  /* 相对定位 */
  position: relative;
}
.qq-end{
  /* 绝对定位 */
  position: absolute;
  right: 10px;
  top: 4px;
  font-size: 15px;
  color: #363636;
}
.tips-out{
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}
.reg-items{
  display: flex;
  align-items: center;
  color: gray;
}
.line-reg{
  margin: 0 10px;
  width: 1px;
  background-color: gray;
  height: 15px;
}
.bottom-tip{
  display: flex;
  width: 100%;
  justify-content: center;
  position: absolute;
  bottom: 20px;
  color: gray;
  font-size: 14px;
  cursor: pointer;
}
</style>

