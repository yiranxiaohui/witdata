import { Tag } from "../system/tag/type"
import { User } from "../user/type"

export type Community = {
    id: string,
    name: string,
    title: string
    url: string,
    description: string,
    creator: string
}

export type Article = {
    id: string,
    content: string,
    tagId: string,
    communityId: string
    authorId: string,
}

export type ArticleVo = {
    id: string,
    content: string,
    tag: Tag,
    community: Community,
    user: User
}