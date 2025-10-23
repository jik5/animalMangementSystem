<script setup lang="ts">
import {useRouter} from "vue-router";
const router = useRouter()
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
const store = useAnimalStore()
const {user} = storeToRefs(store)
</script>

<template>
  <div class="header-out">
    <div class="top-item">
      <div>欢迎用户【{{ user.username }}】</div>
      <div @click="router.push('/myBuyCard')">我的订单</div>
      <div @click="router.push('/cart')">购物车</div>
      <div @click="router.push('/')">退出系统</div>
    </div>
  </div>
</template>

<style scoped>

  .top-item{
    background-color: lightgray;
    height: 30px;
    display: flex;
    justify-content: flex-end;
    align-items: center;
    padding-right: 25px;
  }
  .top-item div{
    margin-left: 20px;
    cursor: pointer;
  }
</style>