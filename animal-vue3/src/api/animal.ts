import request from "@/util/request";
export const getAllStadium = ()=>request({
    url: '/animal/queryAllStadiumList',
})

export const getAllType = ()=>request({
    url: '/animal/queryAllAnimalType',
})

export const getAllAnimalByType = (typeId:any)=>request({
    url: '/animal/queryAllAnimalByType',
    params:{typeId}
})

export const getAllStadiumEcharts = ()=>request({
    url: '/animal/getAllStadiumEcharts'

})
export const getSellCountEcharts = ()=>request({
    url: '/animal/getSellCountEcharts'

})

export const getAllAnimal = (queryForm:any)=>request({
    url: '/animal/getAllAnimal',
    params:queryForm
})

export const getAllAnimalType = ()=>request({
    url: '/animal/getAllAnimalType'

})
export const getAllRules = (id:any)=>request({
    url: '/animal/getAllRules',
    params:{id}

})

export const getAllAnimalByUid = (uid:any)=>request({
    url: '/animal/getAllAnimalByUid',
    params:{uid}

})
export const getAllAnimalByNotUid = (uid:any)=>request({
    url: '/animal/getAllAnimalByNotUid',
    params:{uid}

})

export const addMyAnimals = (item:any)=>request({
    url: '/animal/addMyAnimals',
    method:'POST',
    data:item

})
/* 智能出票 */
export const getAiStadiumList = (money:any)=>request({
    url: '/animal/getAiStadiumList',
    params:{money}

})
export const getAllAnimals = () => request({
    url: '/animal/getAllAnimals',
    method: 'get'
})
// 新增动物
export const addAnimal = (data:any) => {
    return request({
        url: '/animal/addAnimal',
        method: 'post',
        data
    })
}

// 修改动物信息
export const updateAnimal = (data:any) => {
    return request({
        url: '/animal/updateAnimal',
        method: 'post',
        data
    })
}

// 删除动物
// 在 @/api/animal.ts 文件中检查删除方法
export const deleteAnimal = (id: number) => {
    return request({
        url: `/animal/deleteAnimal/${id}`, // 检查这个路径
        method: 'post' // 或者 'delete'
    })
}
// 添加饲养规范
export const addStandard = (data: any) => {
    return request({
        url: '/animal/addStandard',
        method: 'post',
        data
    })
}

// 更新饲养规范
export const updateStandard = (data: any) => {
    return request({
        url: '/animal/updateStandard',
        method: 'post',
        data
    })
}

// 删除饲养规范
export const deleteStandard = (id: number) => {
    return request({
        url: `/animal/deleteStandard/${id}`,
        method: 'post'
    })
}