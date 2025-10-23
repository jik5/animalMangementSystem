<script setup lang="ts">
import {useAnimalStore} from "@/stores/counter";
import {storeToRefs} from "pinia";
import {onMounted, ref} from "vue";
import {useRouter} from "vue-router";
import router from "@/router";

const store = useAnimalStore()
const {user} = storeToRefs(store)
</script>

<template>
  <div class="common-layout">
    <el-container>
      <el-header>
        <div style="display: flex;align-items: center">
          <img width="50px" src="../../assets/狮子.png" >
          <div style="font-size: 20px;color: white;font-weight: 600">好又多动物园后台管理系统</div>
        </div>
        <div>
          <el-dropdown trigger="click">
            <el-avatar :size="40"  >
              <img :src="user.avatar"/>
            </el-avatar>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item >个人信息</el-dropdown-item>
                <el-dropdown-item @click.native="router.push('/home')">前往客户端</el-dropdown-item>
                <el-dropdown-item @click="router.push('/')">退出系统</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-container>
        <el-aside width="200px">
          <el-menu
              router
              default-active="/animalManage"
              class="el-menu-vertical-demo">
            <el-menu-item index="/animalManage">
              <div style="margin-right: 10px" class="iconfont icon-yeshengdongwu"></div>
              <span>动物信息管理</span>
            </el-menu-item>

              <el-menu-item index="/people">
                <div style="margin-right: 10px" class="iconfont icon-renyuan"></div>
                <span>所有人员管理</span>
              </el-menu-item>

            <el-menu-item index="/rule">
              <div style="margin-right: 10px" class="iconfont icon-fuwuguifan"></div>
              <span>饲养规范管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<style scoped>
.common-layout{
  height: 100%;
}
.el-header{
  background-color: #427c25;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.el-aside{
  background-color: gray;
}
.el-main{
  background-color: #f1f1f1;
}
.el-container{
  height: 100%;
}
.el-menu-vertical-demo{
  height: 100%;
  padding-top: 20px;
}
</style>