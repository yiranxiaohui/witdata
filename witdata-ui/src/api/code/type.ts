import { Instance } from "../docker/type"
import { User } from "../user/type"
import { Environment } from "./environment/type"

export type UserInstance = {
    instanceId: string,
    containerId: string,
    userId: string,
}

export type UserEnvironment = {
    id: string,
    containerId: string,
    name: string,
    user: User,
    instance: Instance,
    status: string,
    environment: Environment
}

export type CodeContent = {
    id: string,
    codeId: string,
    content: string
}