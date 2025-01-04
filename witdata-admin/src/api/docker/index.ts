import request from "@/utils/request";

export const getContainerList = (instanceId: string) => {
    return request.get("/docker/container/list", {
        params: {
            "instanceId": instanceId
        }
    });
}

export const removeContainer = (instanceId: string, containerId: string) => {
    return request.post("/docker/container/remove", {
        'instanceId': instanceId,
        'containerId': containerId
    })
}

export const startContainer = (instanceId: string, containerId: string) => {
    return request.post("/docker/container/start", {
        'instanceId': instanceId,
        'containerId': containerId
    })
}

export const stopContainer = (instanceId: string, containerId: string) => {
    return request.post("/docker/container/stop", {
        'instanceId': instanceId,
        'containerId': containerId
    })
}

export const getInstanceList = () => {
    return request.get("/docker/instance/list");
}