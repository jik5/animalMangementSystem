<script setup lang="ts">

import {onMounted, ref} from "vue";
import {getAllStadium,getAiStadiumList} from "@/api/animal";
import {useRouter} from "vue-router";
import {addOrder} from "@/api/order";
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
import {ElMessage, ElNotification} from "element-plus";
const store = useAnimalStore()
const {user} = storeToRefs(store)
const router = useRouter()
const toDetails = (item:any)=>{
  router.push({path:"/sallDetails",query:{obj:JSON.stringify(item)}})
}
const swiperList = ref([
    ,
    '../assets/swiper2.png',
    '../assets/swiper3.png',
])
const dialogVisible = ref(false)

const price = ref(50)
const showStep = ref(false)
const loading = ref(false)
const svg = `
        <path class="path" d="
          M 30 15
          L 28 17
          M 25.61 25.61
          A 15 15, 0, 0, 1, 15 30
          A 15 15, 0, 1, 1, 27.99 7.5
          L 15 15
        " style="stroke-width: 4px; fill: rgba(0, 0, 0, 0)"/>
      `
const fastBuy = ()=>{
  dialogVisible.value = true
  showStep.value = true
  loading.value = true
  setTimeout(()=>{
    getAiStadiumList(order.value.sum).then(res=>{
      if(res.data.data.money != 0){
        ElNotification.warning({
          title:'提示',
          type:'warning',
          duration:0,
          message:`为您快速出票的金额还剩${res.data.data.money.toFixed(2)}元未使用，已经原路退回，注意查收`
        })
      }else {
        ElNotification.success({
          title:'提示',
          type:'success',
          message:`已为您智能规划场地，金额已全部用完，并产生优惠`
        })
      }
      loading.value = false
      btShow.value = false
      res.data.data.stadiumList.forEach(x=>{
           x.num = 1
          order.value.carList.push(x)
      })
    })

  },3000)
}
const queryStadiumList = ()=>{
  getAllStadium().then(res=>{
    stadiumList.value = res.data.data
  })
}
const stadiumList = ref([])
onMounted(()=>{
  queryStadiumList()
})
const btShow = ref(true)
const order= ref({
  type:1,
  uid: user.value.id,
  sum: 50,
  carList:[]
})
const addOrder1 = ()=>{

  addOrder(order.value).then(res=>{
    if(res.data.code === 200){
      dialogVisible.value = false
      ElNotification({
        title: '支付成功',
        message: '请前往订单中心查看订单',
        type: 'success',
      })
    }else {
      ElMessage.error("支付失败")
    }

  })
}
</script>

<template>
  <div class="sall">
    <div style="position: relative">
      <div class="lineOut">
        <div class="lineClass"></div>
        <div class="title">快速购买</div>
      </div>
      <el-carousel height="400px" type="card" style="border-radius: 10px" :interval="5000" arrow="always">
        <el-carousel-item  >
          <img class="swiperImg" src="../assets/swiper.png" >
        </el-carousel-item>
        <el-carousel-item >
          <img class="swiperImg" src="../assets/swiper2.png" >
        </el-carousel-item>
        <el-carousel-item >
          <img class="swiperImg" src="../assets/swiper3.png" >
        </el-carousel-item>
      </el-carousel>
      <el-button class="buyBt" type="danger" @click="dialogVisible = true"><el-icon style="margin-right: 20px"><ShoppingCartFull /></el-icon>快速购买</el-button>
    </div>
    <div style="margin-bottom: 25px">注意: 快速购买（可以根据购买价格自动推荐可前往的场馆参观）</div>
    <div >
      <div class="lineOut">
        <div class="lineClass"></div>
        <div class="title">所有场馆</div>
      </div>
      <div class="gridClass">
        <div class="card" @click="toDetails(item)" v-for="(item,index) in stadiumList" :key="index">
          <div style="position: relative;height: 100%">
            <img width="100%" height="100%" style="border-radius: 10px" :src="$basePath + item.pic" >
            <div class="title-position">
              <div style="font-size: 28px;color: white;font-weight: 600">{{item.name}}</div>
              <div style="font-size: 16px;color: #e0e0e0;font-weight: 600">{{item.title}}</div>
            </div>
          </div>
         </div>

      </div>
    </div>
    <el-dialog  v-model="dialogVisible" title="快速购买（智能推荐）" >
      <div>
        <div class="tip-title">最低价</div>
        <el-input v-model="order.sum" style="width: 200px;height: 40px" placeholder="最低价格50元起" type="number">
          <template #append>
            元
          </template>
        </el-input>
        <div class="tip-title">购买须知：</div>
        <span style="color: gray"><span style="color: red">此方式购买会比单独购买更加优惠！</span>点击" 快速购买按钮 "系统会根据用户填写价格进行场馆筛选，并自动生成可去游玩的场馆名称,可去" <span style="color: red">订单中心</span> "查看购卷信息</span>
      </div>
      <div v-show="showStep"
           style="height: 150px"
           v-loading="loading"
           element-loading-text="正在分配可前往的场馆..."
           :element-loading-spinner="svg"
           element-loading-svg-view-box="-10, -10, 50, 50"
           element-loading-background="#ececec">
        <div class="tip-title">场馆信息</div>
        <el-steps  :active="1" finish-status="success" simple>
          <el-step :title="item.name"  v-for="(item,index) in order.carList" :key="index"></el-step>
        </el-steps>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="success" @click="fastBuy" v-if="btShow">
            快速出票
          </el-button>
          <el-button type="danger" @click="addOrder1" v-else>
            确定购买
          </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
  .sall{
    min-height: 100%;
  }
  .el-carousel__item h3 {
    color: #475669;
    opacity: 0.75;
    line-height: 300px;
    margin: 0;
    text-align: center;
  }

  .el-carousel__item:nth-child(2n) {
    background-color: #99a9bf;
  }

  .el-carousel__item:nth-child(2n + 1) {
    background-color: #d3dce6;
  }
  .buyBt{
    position: absolute;
    bottom: 50px;
    right: 20px;
    width: 200px;
    height: 50px;
    font-size: 18px;
    z-index: 99;
  }
  .lineOut{
    display: flex;
    align-items: center;
    margin: 20px 0;
  }
  .lineClass{
    width: 5px;
    border-radius: 2px;
    height: 25px;
    background-color: rgb(82.4, 155.2, 46.4);
  }
  .title{
    font-size: 18px;
    font-weight: 600;
    margin-left: 5px;
  }
  .gridClass{
    display: grid;
    grid-template-columns: repeat(5,1fr);
    gap: 30px;
  }
  .card{
    width: 250px;
    height: 310px;
    box-shadow: 0 0 3px rgb(82.4, 155.2, 46.4);
    border-radius: 10px;


  }
  .title-position{
    position: absolute;
    bottom: 20px;
    display: flex;
    flex-direction: column;
    align-items: center;
    width: 100%;
  }
  .swiperImg{
    width: 100%;
    height: 100%;
    border-radius: 10px;
  }
  .tip-title{
    font-weight: 600;
    margin: 10px 0;
  }
</style>