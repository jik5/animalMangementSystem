<script setup lang="ts">

import Header from "@/components/header.vue";
import router from "@/router";
import {getAllOrder} from "@/api/order";
import {onMounted, ref} from "vue";
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
const store = useAnimalStore()
const {user} = storeToRefs(store)
const orderList = ref([])
const getAllOrderByUid = ()=>{
  getAllOrder(user.value.id,pageNum.value,pageSize.value).then(res=>{
    orderList.value = res.data.data.rows
    total.value = res.data.data.total
  })
}
onMounted(()=>{
  getAllOrderByUid()
})
const pageNum = ref(1)
const pageSize = ref(6)
const total = ref(0)
const handleSizeChange = (val: number) => {
  pageSize.value = val
  getAllOrderByUid()
}
const handleCurrentChange = (val: number) => {
  pageNum.value = val
  getAllOrderByUid()
}
</script>

<template>
  <div>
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
      <div style="margin: 20px 0">
        <el-row style="flex-wrap: wrap" :gutter="20">
          <el-col :span="8" v-for="(item,index) in orderList" :key="index">
            <el-card class="buy-card" body-style="display:flex;align-items:center;justify-content:space-between">
              <div class="iconfont icon-couponicon juan" v-show="item.type == 1"></div>
              <div style="font-weight: 600;" class="finish-left">{{item.type == 0?'普通票':'快速票'}}<span style="color: gray;font-size: 14px">（{{item.status == 0?'待销费':'已验卷'}}）</span>  </div>
              <div class="finish">完成</div>
              <div style="display: flex;align-items: center;margin-top: 30px">
                <img v-if="item.type === 1" src="../assets/fast.png" width="80px" height="80px" style="border-radius: 10px">
                <img v-else :src="$basePath + item.orderItems[0].pic" width="80px" height="80px" style="border-radius: 10px">
                <div>
                  <div  v-for=" (a,i) in item.orderItems" :key="i" style="display: flex;align-items: center">
                    <div style="font-weight: 600;margin-left: 10px">【{{a.name}}】</div>
                    <div style="font-size: 13px;margin-left: 20px">数量 <span style="font-size: 13px" class="iconfont icon-cheng"></span><span style="font-size: 14px">{{a.num}}</span></div>
                  </div>
                </div>

              </div>
              <div>
                <div style="display: flex;align-items: center">

                  <div style="margin-left: 40px;font-size: 20px;color: #f16146">￥{{item.sum}}</div>
                </div>

              </div>
            </el-card>

          </el-col>
        </el-row>

        <el-pagination
            style="margin-top: 50px"
            v-model:current-page="pageNum"
            v-model:page-size="pageSize"
            :page-sizes="[6, 8, 10, 12]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="total"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
        />
      </div>
    </div>

  </div>
</template>

<style scoped>
.content{
  width: 90%;
  margin: 0 auto;
}
.kind-title {
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  background-color: rgb(82.4, 155.2, 46.4);
  height: 40px;
  width: 200px;
  border-radius: 5px;
}

.buy-card {
  margin-bottom: 20px;
  position: relative;
  height: 170px;
}
.juan{
  position: absolute;
  bottom: 1px;
  right: 10px;
  font-size: 26px;
  color: #ed7f7f;
}
.finish{
  position: absolute;
  top: 16px;
  right: 20px;
  font-size: 13px;
  color: gray;
  cursor: pointer;
}
.finish-left{
  position: absolute;
  top: 10px;
  left: 21px;
  font-size: 16px;
  color: black;
  cursor: pointer;
}
.header-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  box-sizing: border-box;
  padding: 50px 0;
}
</style>