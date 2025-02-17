import request from "@/utils/request"
import { Environment } from "./environment/type"
import { Instance } from "../docker/type"
import { User } from "../user/type"

export const getUserEnvironmentList = (userId: string) => {
    return request.get("/code/list", {
        params: {
            "userId": userId
        }
    })
}

export const createUserEnvironment = (name: string, user: User, instance: Instance, environment: Environment) => {
    return request.post("/code/create", {
        "name": name,
        "user": user,
        "instance": instance,
        "environment": environment
    })
}

export const runCode = (id: string, content: string) => {
    return request.post("/code/run", {
        "id": id,
        "content": content
    });
}

export const getEnvironmentInfoByCodeId = (id: string) => {
    return request.get("/code/environment/info", {
        params: {
            "codeId": id
        }
    })
}