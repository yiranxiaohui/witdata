import { User } from "../user/type"

export type MessageList = {
    sender: User,
    receiver: User,
    list: Array<Message>;
}

export type Message = {
    id: string,
    sessionId: string,
    senderId: string,
    content: string,
    sendTime: string; // 可以是 "HH:MM:SS" 或 ISO 日期时间格式
}

export type Session = {
    id: string,
    senderId: string,
    receiverId: string
}

export type SessionInfo = {
    sessionId: string,
    receiver: User,
    latestMessage: Message,
    unreadCounts: number
}