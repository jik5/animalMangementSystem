import request from "@/util/request";
export const addCart = (cart:any)=>request({
    url:"/order/addCart",
    method:'POST',
    data:cart
})
export const getCart = (userId:any)=>request({
    url:"/order/getCartList",
    params:{userId}
})

export const addOrder = (order:any)=>request({
    url:"/order/addOrder",
    method:'POST',
    data:order
})

export const getAllOrder = (uid:any,pageNum:any,pageSize:any)=>request({
    url:"/order/getAllOrder",
    params:{uid,pageNum,pageSize}
})
