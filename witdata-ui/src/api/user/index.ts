import request from "@/utils/request";

export const getUserInfo = () => {
    return request.get("/user/info");
}

export const getUserInfoById = (userId: string) => {
    return request.get("/user/info", {
        params: {
            'userId': userId
        }
    });
}

export const getUserList = () => {
    return request.get("/user/list");
}

export const searchUserList = (keyword: string) => {
    return request.get("/user/list/search", {
        params: {
            'keyword': keyword
        }
    });
}

export const followUser = (followeeId: string) => {
    return request.post("/user/follow?followeeId="+followeeId)
}

export const uploadAvatar = () => {
    
}
