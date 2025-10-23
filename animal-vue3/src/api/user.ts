import request from "@/util/request";
/* 发送qq邮箱验证码的请求 */
export const sendCode = (email:any)=>request({
    //后端服务器的接口地址
    url:'/user/getCode',
    params:{email}
})

/* 登录 */
export const login = (redisKey:any,code:any,email:any)=>request({
    //后端服务器的接口地址
    url:'/user/login',
    params:{redisKey,code,email}
})
/* 查询所有员工信息 */
export const getAllUserInfo = (user:any)=>request({
    //后端服务器的接口地址
    url:'/user/getAllUserInfo',
    params:user
})

export const addUserInfo = (user:any)=>request({
    url:'/user/addUserInfo',
    method:'POST',
    data:user
})

export const updateUserInfo = (user:any)=>request({
    url:'/user/updateUserInfo',
    method:'POST',
    data:user
})
export const deleteUserInfo = (id: string) => {
    return request({
        url: `/user/delete/${id}`,
        method: 'delete'
    })
}