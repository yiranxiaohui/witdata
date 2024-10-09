import request from "@/utils/request";

export const getUserVO = () => {
    return request.get("/user/vo");
}