import request from "@/utils/request";

export const getContainerList = (instanceId: string) => {
    return request.get("/learning/info")
}