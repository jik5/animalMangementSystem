<script setup lang="ts">

import {onMounted, ref} from "vue";
import {useRouter,useRoute} from "vue-router";
const router = useRouter()
const route = useRoute()
const animalDetails = ref({})
onMounted(()=>{
  animalDetails.value = JSON.parse(route.query.obj as any)
})
</script>

<template>
  <div class="animalDetails">
    <div style="display: flex;align-items: center;justify-content: space-between">
      <div style="font-size: 18px;font-weight: 600;margin-bottom: 25px">动物详情</div>
      <div @click="router.back()" style="font-size: 18px;font-weight: 600;margin-bottom: 25px;cursor: pointer">《 返回</div>
    </div>
    <div>
      <el-row>
        <el-col :span="8">
          <img :src="$basePath + animalDetails.pic" style="border-radius: 10px" width="100%" height="400px">
        </el-col>
        <el-col :span="16">
          <div style="margin-left: 20px">
            <div class="info-right">
              <div class="nameStr">姓名:</div>
              <div class="valueStr">{{animalDetails.name}}</div>
            </div>
            <div class="info-right">
              <div class="nameStr">性别:</div>
              <div class="valueStr">{{ animalDetails.gender }}</div>
            </div>
            <div class="info-right">
              <div class="nameStr">出生:</div>
              <div class="valueStr">{{ animalDetails.habitat }}</div>
            </div>
            <div class="info-right">
              <div class="nameStr">年龄:</div>
              <div class="valueStr">{{ animalDetails.age }}岁</div>
            </div>
            <div class="info-right">
              <div class="nameStr">场馆:</div>
              <div class="valueStr">{{ animalDetails.stadiumName }}</div>
            </div>
            <div class="info-right">
              <div class="nameStr">健康状态:</div>
              <div class="valueStr">
                <el-tag :type="animalDetails.status == 0?'success':'danger'">{{animalDetails.status == 0?'正常':'异常'}}</el-tag>
              </div>
            </div>
            <div class="info-right">
              <div class="nameStr">建议饮食:</div>
              <div class="valueStr">
                <el-tag type="primary">{{animalDetails.foodName}}</el-tag>
              </div>
            </div>
          </div>

        </el-col>
      </el-row>
      <div>
        <div style="font-size: 18px;font-weight: 600;margin: 10px 0">简介</div>
        <div>
         {{animalDetails.introduce}}
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.info-right {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.nameStr {
  font-size: 17px;
}

.valueStr {
  font-size: 18px;
  font-weight: 600;
  margin-left: 20px;
}
</style>