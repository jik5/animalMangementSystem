<script setup lang="ts">
import {addAttendanceRecord,getRecordByToday,getAllRecordByUid} from "@/api/attendance";

import {onMounted, ref} from "vue";
import {ElMessage, ElMessageBox} from "element-plus";
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
const store = useAnimalStore()
const {user} = storeToRefs(store)
const addRecord = ()=>{
  if(!todayRecord.value.id){
    let startTime = getTime(getFullYear() + ' 09:00:00')
    let nowTime = getTime(getNowTime())
    dialogTableVisible.value = true
    dakaFlag.value = startTime > nowTime

  }else {
    ElMessageBox.confirm(
        '今日已打卡，不可重复打卡！',
        'Warning',
        {
          showConfirmButton:false,
          cancelButtonText: '取消',
          type: 'warning',
        }
    )
        .catch(() => {
          ElMessage({
            type: 'info',
            message: '已取消操作',
          })
        })
  }


}
const getNowTime = ()=>{
  const now = new Date();
  const year = now.getFullYear();
  const month = (now.getMonth() + 1).toString().padStart(2, '0');
  const day = now.getDate().toString().padStart(2, '0');
  const hours = now.getHours().toString().padStart(2, '0');
  const minutes = now.getMinutes().toString().padStart(2, '0');
  const seconds = now.getSeconds().toString().padStart(2, '0');

  const formattedTime = `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
  return formattedTime
}
const getFullYear = ()=>{
  const now = new Date();
  const year = now.getFullYear();
  const month = (now.getMonth() + 1).toString().padStart(2, '0');
  const day = now.getDate().toString().padStart(2, '0');
  const formattedTime = `${year}-${month}-${day}`;
  return formattedTime
}
const getTime = (val:any)=>{
  let date = new Date(val)
  let str = date.getTime()
  return str / 1000
}

const dialogTableVisible = ref(false)
const dakaFlag = ref(false)

const confirmRecord = ()=>{
  let obj = {
    uid: user.value.id,
    time: getNowTime(),
    status: dakaFlag.value?1:2
  }
  addAttendanceRecord(obj).then(res=>{
    if(res.data.code === 200){
      ElMessage.success("打卡成功")
      dialogTableVisible.value = false
      getTodayRecord()
      getAllRecord()
    }else {
      ElMessage.error("打卡失败")
    }
  })
}

/* 今日打卡记录 */
const todayRecord = ref({
  id:'',
  uid:'',
  time:'',
  status:-1

})
const getTodayRecord = ()=>{
  getRecordByToday(user.value.id).then(res=>{
    if(res.data.code === 200){
      todayRecord.value = res.data.data
    }
  })
}
/* 获取一周前的时间戳 */
const getPreWeekTime = ()=>{
  const currentDate = new Date()
  const time =  currentDate.getTime();
  const preTime = 4 * 7 * 24 * 60 * 60 * 1000
  return time - preTime
}

/* 所有的打卡记录 */
const recordList = ref([])
const getAllRecord = ()=>{
  getAllRecordByUid(user.value.id).then(res=>{

   /* res.data.data.forEach((x:any)=>{
      recordList.value.push(x.time )
    })*/
    recordList.value = res.data.data
  })
}
onMounted(()=>{
  getTodayRecord()
  getAllRecord()
})
</script>

<template>
  <div class="attendance">
      <el-row style="height: 100%" :gutter="40">
        <el-col :span="4">
          <div class="card-out">
            <div class="kind-title">
              <div>个人信息</div>
            </div>
            <div style="margin-top: 100px">
              <img class="avatar" :src="user.avatar" >
            </div>
            <div style="font-size: 18px;font-weight: 600;margin-top: 50px">当前打卡人（{{user.username}}）</div>
          </div>
        </el-col>
        <el-col :span="12">
          <div class="card-out">
            <div class="kind-title">
              <div>上班打卡</div>
            </div>
            <div style="margin-right: 10px;font-weight: 600;font-size: 18px;margin-top: 50px">上班时间 9:00
              <span style="color: gray">（打卡时间应在九点之前，超过九点视为异常打卡！）</span>
            </div>
            <div  class="dakaStyle" @click="addRecord">
              <div>上班打卡</div>
            </div>
            <div style="display: flex;align-items: center;margin-top: 50px">
              <div style="margin-right: 10px;font-weight: 600;font-size: 18px">今日:</div>
              <div class="tipClass" :style="todayRecord.status  == 1?'color:green':todayRecord.status == 2?'color:red':''">{{todayRecord.status  == 1?'正常打卡':todayRecord.status == 2?'异常打卡':'未打卡'}}</div>
            </div>
          </div>

        </el-col>
        <el-col :span="8">
          <div class="kind-title">
            <div>考勤统计（考勤统计只保留四周内的数据！！）</div>
          </div>
          <div>
            <el-calendar>
              <template #date-cell="{ data }">
                <p :class="data.isSelected ? 'is-selected' : ''">
                  {{ data.day.split('-').slice(1).join('-') }}
                </p>
                <div style="display: flex;flex-direction: column;align-items: center;margin-top: 10px"
                     v-if=" new Date(data.day).getTime() < new Date().getTime() && new Date(data.day).getTime() > getPreWeekTime()">
                  <img v-if="recordList.find(x=>x.time == data.day  && x.status == 1 )" width="20px" src="../assets/ydk.png" >
                  <img v-else-if="recordList.find(x=>x.time == data.day  && x.status == 2 )" width="20px" src="../assets/wd.png" >
                  <div v-else style="color: gray;font-size: 13px">未打卡</div>
                </div>
              </template>
            </el-calendar>

          </div>
        </el-col>
      </el-row>

    <el-dialog v-model="dialogTableVisible"  title="打卡提示" width="500">
      <div style="display: flex;align-items: center">
        <h3 style="margin-right: 10px">当前打卡状态为</h3>
        <div :style="dakaFlag?'color:green;font-size:18px':'color:red;font-size:18px'">{{dakaFlag?'正常打卡':'异常打卡'}}</div>
        <span style="margin-left: 10px;font-size: 16px">
          是否继续打卡？
        </span>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="confirmRecord">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.attendance{
  height: 100%;
}
.kind-title{
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  background-color: #7d9d6d;
  height: 40px;
  /*width: 200px;*/
  border-radius: 5px;
  width: 100%;
}
.avatar{
  width: 200px;
  height: 200px;
  border-radius: 10px;
  border: 2px solid rgb(82.4, 155.2, 46.4);
}
.card-out{
  display: flex;
  align-items: center;
  flex-direction: column;
}
.dakaStyle{
  display: flex;
  align-items: center;
  justify-content: center;
  width: 200px;
  height: 200px;
  border-radius: 50%;
 background-image: linear-gradient(to right,#379d37, #54d354);
  color: white;
  margin-top: 50px;
  box-shadow: 0 0 4px gray;
  cursor: pointer;
}
.is-selected {
  color: #1989fa;
}
.tipClass{
  font-size: 18px;
  font-weight: 600;
}
</style>