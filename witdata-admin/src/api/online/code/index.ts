import request from "@/utils/request";

export const getUserInstanceList = (userId: string) => {
    return request.get('/online/code/list', {
        params: {
            'userId': userId
        }
    })
}