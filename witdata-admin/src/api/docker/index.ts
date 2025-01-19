import request from "@/utils/request";
import type { Instance } from "./type";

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

export const getImageList = (instanceId: string) => {
    return request.get("/docker/image/list", {
        params: {
            'instanceId': instanceId
        }
    });
}

export const removeImage = (instanceId: string, imageId: string) => {
    return request.post("/docker/image/remove", {
        'instanceId': instanceId,
        'imageId': imageId
    })
}

export const createExecute = (instanceId: string, containerId: string) => {
    return request.post("/docker/execute/create", {
        "instanceId": instanceId,
        "containerId": containerId
    })
}

export const startExecute = (instanceId: string, executeId: string) => {
    return request.post("/docker/execute/start", {
        "instanceId": instanceId,
        "executeId": executeId
    })
}

export const sendCommand = (instanceId: string, executeId: string, command: string) => {
    return request.post("/docker/execute/send", {
        "instanceId": instanceId,
        "executeId": executeId,
        "command": command
    })
}

export const editInstance = (instance: Instance) => {
    return request.post("/docker/instance/edit", {
        "id": instance.id,
        "name": instance.name
    })
}

export const removeInstance = (instanceId: string) => {
    return request.post("/docker/instance/remove", {
        "id": instanceId
    })
}

export const pullImage = (instanceId: string, imageName: string) => {
    return request.post("/docker/image/pull", {
        "instanceId": instanceId,
        "tag": imageName
    })
}