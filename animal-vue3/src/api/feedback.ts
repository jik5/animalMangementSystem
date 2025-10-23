import request from "@/util/request";

export const addFeedBack = (feedForm:any)=>request({
    url:"/animal/addFeedBack",
    method:'POST',
    data:feedForm
})

export const  getAllFeedList = ()=>request({
    url:'/animal/getAllFeedList'
})