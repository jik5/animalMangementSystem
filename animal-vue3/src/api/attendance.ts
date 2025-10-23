import request from "@/util/request";

export const addAttendanceRecord = (form:any)=>request({
    url: '/user/attendance',
    method: 'POST',
    data: form
})

export const getRecordByToday = (uid:any)=>request({
    url: '/user/getRecordByToday',
    params:{uid}
})

export const getAllRecordByUid= (uid:any)=>request({
    url: '/user/getAllRecordByUid',
    params:{uid}
})