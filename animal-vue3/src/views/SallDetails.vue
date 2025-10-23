<script setup lang="ts">

import {onMounted, ref} from "vue";
import {useRoute} from "vue-router";
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
import {ElMessage} from "element-plus";

const store = useAnimalStore()
const {carList}  = storeToRefs(store)
const route = useRoute()
const stadiumForm = ref({
  id:'',
  name:'',
  title:'',
  introduce:'',
  pic:'',
  price:0,
  stadiumItems:[]
})
onMounted(()=>{
  stadiumForm.value = JSON.parse(route.query.obj as string)
})
const num = ref(1)
//加入购物车
const addCarInfo =()=>{
  let obj = {
      id:stadiumForm.value.id,
      name:stadiumForm.value.name,
      title:stadiumForm.value.title,
      pic:stadiumForm.value.pic,
      price:stadiumForm.value.price,
      num:num.value
  }
  store.addCar(obj)

}
</script>

<template>
  <div class="details">
    <div class="detailsCard">
      <img :src="$basePath + stadiumForm.pic" height="280px" width="400px" style="border-radius: 5px">
      <div style="margin-left: 20px;width: 1000px">
        <div class="details-title">{{stadiumForm.name}} 【{{stadiumForm.title}}】</div>
        <div>简介：</div>
        <div>{{ stadiumForm.introduce }}</div>
      </div>
      <div class="buy-bt">
        <div>
            <el-input-number style="margin-right: 10px;height: 40px" v-model="num" :min="1" :max="10" @change="handleChange" />
            <el-button @click="addCarInfo" type="warning" style="height: 40px;margin-right: 20px">加入购物车</el-button>
        </div>
        <div>
          <div style="color: gray">售价：<span style="color: #f56c6c;font-size: 20px">￥{{stadiumForm.price}} 元</span></div>
          <el-button style="width: 130px;height: 40px;margin-top: 10px" type="danger">购 买</el-button>
        </div>

      </div>
    </div>

    <div class="content-item">
      <div class="lineOut">
        <div class="lineClass"></div>
        <div class="title">场馆观景项目</div>
      </div>
      <div class="gridClass">
        <div class="item-out" v-for="(item,index) in stadiumForm.stadiumItems" :key="index">
          <div>
            <img height="200px" width="250px" style="border-radius: 5px" :src="$basePath + item.pic">
          </div>
          <div style="margin-left: 5px;padding-bottom: 20px">
            <div style="font-size: 16px;font-weight: 600">{{item.name}}</div>
            <div>简介：</div>
            <div style="font-size: 13px">{{item.introduce}}</div>
          </div>

        </div>
      </div>

    </div>
  </div>
</template>

<style scoped>
.details {
  min-height: 100%;
}

.detailsCard {
  height: 280px;
  width: 100%;
  margin: 0 auto;
  background-color: white;
  padding: 10px;
  box-sizing: content-box;
  display: flex;
  position: relative;
}

.details-title {
  font-size: 23px;
  font-weight: 600;
}

.buy-bt {
  position: absolute;
  right: 50px;
  bottom: 20px;
  display: flex;
  align-items: flex-end;
}

.content-item {
  margin-top: 20px;
  background-color: white;
  padding: 10px;
  box-sizing: content-box;
}

.title {
  font-size: 18px;
  font-weight: 600;
  margin-left: 5px;

}

.item-out {
  display: flex;
  flex-direction: column;
  box-shadow: 0 0 2px gray;
  width: 250px;
  min-height: 300px;
  max-height: 800px;
  border-radius: 5px;

}
.gridClass{
  display: grid;
  grid-template-columns: repeat(5,1fr);
  gap: 30px;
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
</style>