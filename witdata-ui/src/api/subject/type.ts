import { UserVo } from "../user/type";

export type Subject = {
    id: string,
    name: string,
    avatar: string,
    creator: UserVo,
}