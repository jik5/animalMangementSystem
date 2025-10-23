<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
import {useRouter, useRoute} from "vue-router";
import {storeToRefs} from "pinia";
import {useAnimalStore} from "@/stores/counter";
import {watch} from "vue";
const {activeName} = storeToRefs(useAnimalStore())
const router = useRouter()
const route = useRoute()
watch(route,()=>{
  if(route.path == "/animalList" || route.path == "/animalDetails"){
    activeName.value = "/animalInfo"
  }else{
    activeName.value = route.path

  }
})
</script>

<template>
  <!--  路由出口  -->
  <RouterView />
</template>

<style scoped>

</style>
