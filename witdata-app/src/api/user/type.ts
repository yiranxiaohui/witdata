
export type User = {
    id: string,
    sex: string,
    avatar: string,
    nickname: string,
    username: string,
    password: string,
    phone: string,
    roleCode: string
}

export type UserInfo = {
    id: string,
    sex: string,
    avatar: string,
    nickname: string,
    username: string,
    password: string,
    phone: string,
    email: string,
    status: number
}

export type UserVo = {
    id: string,
    avatar: string,
    nickname: string,
}