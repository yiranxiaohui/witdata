import request, { type Result } from "@/utils/request";
import type { UserInfo } from "./type";
import axios from "axios";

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

export const getUserInfoList = async () => {
    const res = await request.get("/user/info/list");
    const userInfoList = res.data as UserInfo[];
    return userInfoList;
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

export const deleteUser = (userId: string) => {
    return request.delete("/user/delete", {
        params: {
            "userId": userId
        }
    })
}

export const editUserInfo = (userInfo: UserInfo) => {
    return request.put("/user/info/edit", userInfo)
}

export const editPassword = (userId: string, password: string) => {
    return request.put("/user/password/edit", {
        "id": userId,
        "password": password
    })
}

export const getUserIp = async () => {
    const instance = axios.create();
    const res = await instance.get("https://api.ipify.org/?format=json") as Result;
    const data = res.data as {ip: string}
    return data.ip;
}

export const getRoleByUserId = (userId: string) => {
    return request.get("/user/role", {
        params: {
            "userId": userId
        }
    });
}