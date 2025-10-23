<script setup lang="ts">
import {onMounted, ref} from "vue";
import { useRoute,useRouter } from 'vue-router'
import {addCart, getCart,addOrder} from "@/api/order";
import Header from "@/components/header.vue"
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
import {ElMessage, ElNotification} from "element-plus";
import router from "@/router";
const store = useAnimalStore()
const {user} = storeToRefs(store)
/**************************购物车列表*******************************/
const carList = ref([])
const getCartList = ()=>{
  getCart(user.value.id).then(res=>{
    carList.value = JSON.parse(res.data.data || '[]')
  })
}
onMounted(()=>{
  getCartList()
})
const selectNum = ref(0)
const selectPrice = ref(0)
const selectItems = ref<Array<any>>([])
const selectChecked = (item:Array<any>)=>{
  selectItems.value = item
  selectPrice.value = 0
  selectNum.value =  item.length
  item.forEach((x)=>{
    selectPrice.value += (x.price * x.num)
  })
}
const searchName = ref('')
const searchCart = ()=>{
  if(searchName.value){
   carList.value =  carList.value.filter(x=>{return  x.name.includes(searchName.value)})
  }else {
    getCartList()
  }
}
/****************** 结算 ******************/

const difference = (arr1:Array<any>, arr2:Array<any>)=> {
  return arr1.filter(item => !arr2.includes(item));
}
const priceAll = ()=>{
  if(selectItems.value.length){
    let newCar =  difference(carList.value,selectItems.value)
    store.carList = newCar as any
    let obj = {
      userId:store.user.id,
      cartList:JSON.stringify(newCar)
    }
    addCart(obj).then(res=>{
      if(res.data.code === 200){
        //添加订单
        let order = {
          type:0,
          uid:store.user.id,
          sum:selectPrice.value,
          carList:selectItems.value
        }
        addOrder(order).then(res=>{
          if(res.data.code === 200){
            getCartList()
            ElNotification({
              title: '快速支付成功',
              message: '请前往订单中心查看订单',
              type: 'success',
            })
          }else {
            ElMessage.success("结算失败")
          }
        })

      }else{
        ElMessage.success("结算失败")
      }
    })
  }else {
    ElMessage.error("请先选择要结算的商品")
  }
}
</script>

<template>
    <div class="cart-container">
      <Header></Header>
      <div class="content">
        <div class="header-top">
          <div style="display: flex;align-items: center">
            <img @click="router.push('/sall')" width="300px" style="margin-left: -10px;cursor: pointer" src="../assets/headerLog.png" >
          </div>
          <div style="display: flex;align-items: center">
            <el-input v-model="searchName" style="width: 250px;margin-right: 10px" placeholder="请输入要搜索的内容"></el-input>
            <el-button type="primary" @click="searchCart">搜 索</el-button>
          </div>
        </div>
        <el-card>
          <div style="font-size: 17px;font-weight: 600;margin-bottom: 30px">购物车（全部）</div>
          <el-table @select="selectChecked" @select-all="selectChecked" :data="carList" style="width: 100%">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="" label="商品信息"  width="400">
              <template #default="scope">
                <div style="display: flex">
                  <img width="70px" height="70px" :src="$basePath +  scope.row.pic" >
                  <div style="margin-left: 20px">
                    <div>【{{scope.row.name}}】</div>
                    <div>{{scope.row.title}}</div>
                  </div>

                </div>
              </template>
            </el-table-column>
            <el-table-column prop="price" label="单价" width="200">
              <template #default="scope">
                  <div>￥{{scope.row.price}}</div>
              </template>
            </el-table-column>
            <el-table-column  label="数量" >
              <template #default="scope">
                <div style="display: flex;align-items: center">
                  <div class="iconfont icon-cheng"></div>
                  <div>{{scope.row.num}}</div>
                </div>
              </template>
            </el-table-column>
            <el-table-column  label="金额" >
              <template #default="scope">
                <div>￥{{scope.row.price * scope.row.num}}</div>
              </template>
            </el-table-column>
            <el-table-column prop="address" label="操作" >
              <template #default="scope">
                <el-button style="color: #fd6060" type="text">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
          <div style="display: flex;justify-content: flex-end;margin: 30px 0">
            <div style="font-size: 12px">已选 <span style="margin: 0 10px;font-size: 18px;font-weight: 600">{{selectNum}}</span> 件  合计  <span style=";margin:0 10px;font-size: 18px;font-weight: 600">{{selectPrice}}</span> 元</div>
            <div style="margin-left: 30px"><el-button style="border-radius: 20px" type="primary" @click="priceAll">结算</el-button></div>
          </div>
        </el-card>
      </div>

    </div>
</template>

<style scoped>
.header-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  box-sizing: border-box;
  padding: 50px 0;
}
.content{
  width: 90%;
  margin: 0 auto;
}
</style>
