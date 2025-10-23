import { ref, computed } from 'vue'
import { defineStore } from 'pinia'
import {addCart} from "@/api/order";
import {ElMessage} from "element-plus";

/* 状态存储管理  项目中公共的存储空间 */
export const useAnimalStore = defineStore('animalStore', () => {
    const activeName = ref('/sall')
    const basePath = ref('http://localhost:9090')
    const user = ref({
        id:1,
        username:'大白',
        password:'123123',
        email:'123@qq.com',
        avatar:'http://localhost:9090/pics/user/nailong.jpg'
    })
    const car = ref({
        id:'',
        title:'',
        name:'',
        price:'',
        num:''
    })
    //购物车列表
    const carList = ref([])
    const addCar = (car:any)=>{
        let goods =  carList.value.find((x)=>x.id == car.id)
        if(goods){
            goods.num  += car.num
        }else {
            carList.value.push(car)
        }
        addAxios()
    }
    const addAxios = ()=>{
        let obj = {
            userId:user.value.id,
            cartList:JSON.stringify(carList.value)
        }
        addCart(obj).then(res=>{
            if(res.data.code === 200){
                ElMessage.success("加入购物车")
            }else{
                ElMessage.success("添加失败，请稍后重试")
            }
        })
    }


  return {car, carList,addCar,user,activeName,addAxios,basePath }


},
    {
      persist: true
    }
)
