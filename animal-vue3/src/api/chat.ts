import request from "@/utils/request"

export const chatAPI = {
    // 普通对话
    generate: (message: string) => {
        return request.get('/chat/ai/generate', {
            params: { message }
        })
    },

    // 流式对话
    generateStream: (message: string) => {
        return request.get('/chat/ai/generateStream', {
            params: { message },
            responseType: 'stream'
        })
    },

    // 健康检查
    health: () => {
        return request.get('/chat/health')
    }
}