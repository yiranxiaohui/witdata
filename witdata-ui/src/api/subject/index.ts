import request from "@/utils/request";
import { Subject } from "./type";

export const createSubject = (Subject: Subject, avatar: File) => {
    return request.post("/subject/create", {
        "name": Subject.name,
        "avatar": avatar,
    }, {
        headers: {
            "Content-Type": "multipart/form-data"
        },
        timeout: 60000
    });
}

export const getSubjectList = () => {
    return request.get("/subject/list");
}

export const getSubjectInfo = (id: string) => {
    return request.get("/subject/info", {
        params: {
            "id": id
        }
    });
}

export const getQuestionListBySubjectId = (subjectId: string) => {
    return request.get("/question/list", {
        params: {
            "subjectId": subjectId
        }
    })
}