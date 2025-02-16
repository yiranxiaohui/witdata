
export type Log = {
    userId: string,
    ip: string,
    type: string,
    content: string,
}

export type VisitTimes = {
    count: number[],
    date: string[],
}