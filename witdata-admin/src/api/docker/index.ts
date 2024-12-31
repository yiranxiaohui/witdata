import request from "@/utils/request";

export const getContainerList = () => {
    return request.get("/docker/container/list");
}

export const removeContainer = (id: string) => {
    return request.delete("/docker/container/remove?containerId="+id)
}

export const startContainer = (id: string) => {
    return request.post("/docker/container/start?containerId="+id)
}

export const stopContainer = (id: string) => {
    return request.post("/docker/container/stop?containerId="+id)
}