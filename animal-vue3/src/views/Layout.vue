<script setup lang="ts">
import {ref, watch} from "vue";
import Header from "@/components/header.vue"
import {useRouter, useRoute} from "vue-router";
import {storeToRefs} from "pinia";
import {useAnimalStore} from "@/stores/counter";
const {activeName,user} = storeToRefs(useAnimalStore())
const router = useRouter()
const route = useRoute()


</script>

<template>
  <div class="layout">
    <div class="header">
      <Header></Header>
      <div class="header-top">
        <div style="display: flex;align-items: center">
          <img width="300px" style="margin-left: -10px" src="../assets/headerLog.png">
        </div>
        <div style="display: flex;align-items: center">
          <el-input style="width: 250px;margin-right: 10px" placeholder="请输入要搜索的内容"></el-input>
          <el-button type="primary">搜 索</el-button>
        </div>
      </div>
      <div>

        <el-menu
            router
            :default-active="activeName"
            class="el-menu-demo"
            mode="horizontal"
        >
          <el-menu-item  index="/sall">售票</el-menu-item>
          <el-menu-item index="/animalInfo">动物信息</el-menu-item>
          <el-menu-item index="/feedback">信息反馈</el-menu-item>
          <el-menu-item v-show="user.role != 3" index="/attendance">员工考勤打卡</el-menu-item>
          <el-menu-item v-show="user.role != 3" index="/tongji">售票统计</el-menu-item>
          <el-menu-item v-show="user.role != 3" index="/chat">智慧助手</el-menu-item>
        </el-menu>
      </div>
    </div>
    <div style="padding: 40px 20px;box-sizing: border-box;background-color: #f4f7fb;flex: 1">
      <router-view></router-view>
    </div>
  </div>
</template>

<style scoped>
.layout {
  min-height: 100%;
  display: flex;
  flex-direction: column;
}

.header {
  height: 180px;
}

.header-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 20px;
  box-sizing: border-box
}


:deep(.el-menu--horizontal.el-menu) {
  border-bottom: 1px solid rgb(82.4, 155.2, 46.4);
}

:deep( .el-menu-item.is-active) {
  font-size: 18px;
  font-weight: 600;
}

:deep( .el-menu-item) {
  font-size: 18px;
  font-weight: 600;
}
</style>