<script setup lang="ts">
import {useRouter,useRoute} from "vue-router";
import {onMounted, ref, watch} from "vue";
const router = useRouter()
const route = useRoute()
import {getAllAnimalByType} from "@/api/animal";

const toDetails = (item:any)=>{
  router.push({path:"/animalDetails",query:{obj:JSON.stringify(item)}})
}
const getAllAnimalList = ()=>{
  getAllAnimalByType(typeId.value).then(res=>{
    animalList.value = res.data.data
  })
}
const animalList = ref([])
const typeId = ref(0)
onMounted(()=>{
  typeId.value =  route.query.typeid
  getAllAnimalList()
})
watch(route,()=>{
  typeId.value = route.query.typeid
  getAllAnimalList()
})
</script>

<template>
  <div>
    <div style="font-size: 18px;font-weight: 600;margin-bottom: 25px">动物列表</div>
    <div class="gridClass">
      <div class="card" @click="toDetails(item)" v-for="(item,index) in animalList" :key="index">
        <div style="position: relative;height: 100%">
          <img width="100%" height="100%" style="border-radius: 10px" :src="$basePath + item.pic" >
          <div class="title-position">
            <div style="font-size: 22px;color: white;font-weight: 600">{{ item.name }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.gridClass{
  display: grid;
  grid-template-columns: repeat(5,1fr);
  gap: 30px;
}
.card{
  width: 200px;
  height: 200px;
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
</style>