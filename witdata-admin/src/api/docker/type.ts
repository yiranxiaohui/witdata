export type UserContainer = {
    id: string,
    name: string,
    userId: string,
    status: number,
    delFlag: boolean,
    created: string,
    updated: string
}

export type Container = {
    id: string,
    names: string[],
    image: string,
    created: string,
    state: string,
    status: string
}

export type Instance = {
    id: string,
    name: string,
    ip: string,
    updated: string,
    status: number
}

export type Image = {
    id: string,
    repoTags: string[],
    created: number
}

export type Term = {
    enable: boolean,
    instanceId: string,
    executeId: string,
    input: string
}