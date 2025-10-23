<script setup lang="ts">

import {onMounted, ref} from "vue";
import {useRouter,useRoute} from "vue-router";
import {getAllType} from "@/api/animal";

const router = useRouter()
const route = useRoute()
const chooseFlag = ref(2)
const chooseType = (item:any)=>{
  chooseFlag.value = item.id
  router.push({path:"/animalList",query:{typeid:item.id}})
}
const typeList = ref([])
const getAllTypeList = ()=>{
  getAllType().then(res=>{
    typeList.value = res.data.data
  })
}
onMounted(()=>{
  router.push({path:"/animalList",query:{typeid:2}})
  getAllTypeList()
})
</script>

<template>
  <div class="animal">
      <div>
        <el-row :gutter="20">
          <el-col :span="5">
            <div>
              <div class="kind-title">
                <div>所有动物分类</div>
              </div>
              <div style="display: flex;flex-direction: column;align-items: center">
                <div :style="chooseFlag == item.id?'background-color: rgb(82.4, 155.2, 46.4);color:white':''" class="type-hz" v-for="(item,index) in typeList" :key="index" @click="chooseType(item)">
                  <div>{{item.name}}</div>
                </div>
              </div>
            </div>
          </el-col >
          <el-col :span="19">
            <router-view></router-view>
          </el-col>
        </el-row>
      </div>
  </div>
</template>

<style scoped>
.animal{
  min-height: 100%;

}
.kind-title{
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  background-color: rgb(82.4, 155.2, 46.4);
  height: 40px;
}
.type-hz{
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #e0eee0;
  width: 100%;
  margin-top: 10px;
  cursor: pointer;
}

</style>