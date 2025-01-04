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
    created: number,
    state: string,
    status: string
}

export type Instance = {
    id: string,
    ip: string,
    updated: string,
    status: number
}