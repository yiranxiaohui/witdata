import request from "@/utils/request"

export const getUserInstanceList = (userId: string) => {
    return request.get("/online/code/list", {
        params: {
            "userId": userId
        }
    })
}

export const createUserInstance = (instanceId: string, imageId: string, userId: string) => {
    return request.post("/online/code/create", {
        'instanceId': instanceId,
        'imageId': imageId,
        'userId': userId
    })
}