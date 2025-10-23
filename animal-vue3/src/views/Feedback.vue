<script setup lang="ts">
import {onMounted, ref} from "vue";
import type {UploadFile, UploadFiles} from "element-plus";
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
const store = useAnimalStore()
const {user} = storeToRefs(store)
import {addFeedBack,getAllFeedList} from "@/api/feedback";
import {ElMessage} from "element-plus";

const feedForm = ref({
  uid:0,
  content:'',
  feedBackPics:[]
})
const fileList = ref([])
const success = (response: any, uploadFile: UploadFile, uploadFiles: UploadFiles) => {
  feedForm.value.feedBackPics.push(response.data)
}
const addFeedback1 = ()=>{
  feedForm.value.uid = user.value.id
  addFeedBack(feedForm.value).then(res=>{
    if( res.data.code === 200){
        ElMessage.success('反馈成功')
      getAllData()
    }
  })
}
const getAllData = ()=>{
  getAllFeedList().then(res=>{
    feedList.value = res.data.data.rows
  })
}
const feedList = ref([])
onMounted(()=>{
  getAllData()
})
</script>

<template>
  <div class="feedBack">
    <el-backtop :right="100" :bottom="100" />
    <el-row :gutter="30">
      <el-col :span="18">
        <div>
          <div class="kind-title">
            <div>所有反馈信息</div>
          </div>
          <div style="width: 600px;margin: 30px 0">
            <div v-for="(item,index) in feedList" :key="index">
              <div class="header-left">
                <div><img width="40px" height="40px" style="border-radius: 50%" :src="$basePath + item.pic" ></div>
                <div style="margin-left: 10px">
                  <div style="font-weight: 600">{{item.username}}</div>
                  <div>{{item.publishTime}}</div>
                </div>
              </div>
              <div style="margin-left: 50px">
                <div style="margin: 10px 0 ">{{item.content}}</div>
                <div class="header-left" style="flex-wrap: wrap">
                  <img width="160px" height="160px" style="border-radius: 10px;margin:0 10px 10px 0" :src="$basePath + item1" v-for="(item1,index) in item.feedBackPics" :key="index">
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div>
          <div class="submit-out">
              <div style="text-align: center;font-size: 20px;font-weight: 600">提交反馈信息</div>
            <el-form :model="feedForm" style="margin-top: 20px">
              <el-form-item>
                <el-input v-model="feedForm.content"  type="textarea" placeholder="请输入要反馈的内容..."></el-input>
              </el-form-item>
                <div style="margin: 10px 0">上传图片</div>
                <el-upload
                    v-model:file-list="fileList"
                    action="http://localhost:9090/upload/uploadImg?type=feedback"
                    list-type="picture-card"
                    :on-success="success"
                >
                  <el-icon><Plus /></el-icon>
                </el-upload>
              <el-form-item>
                <el-button @click="addFeedback1" type="primary" style="width: 100%;height: 40px;margin-top: 100px">提交反馈</el-button>
              </el-form-item>
            </el-form>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
  .feedBack{
    min-height: 100%;
  }
  .kind-title{
    display: flex;
    align-items: center;
    justify-content: center;
    color: white;
    background-color: rgb(82.4, 155.2, 46.4);
    height: 40px;
    width: 200px;
    border-radius: 5px;
  }
  .header-left{
    display: flex;
    align-items: center;
  }
  .submit-out{
    min-height: 400px;
    max-height: 700px;
    border-radius: 10px;
    border: 1px solid rgb(82.4, 155.2, 46.4);
    padding: 10px;
    box-sizing: border-box;
    background-color: white;
  }
  :deep(.el-textarea__inner){
    height: 70px;
  }
  :deep(.el-upload--picture-card){
    height: 80px;
    width: 80px;
  }
</style>