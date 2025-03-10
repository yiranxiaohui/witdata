import request from "@/utils/request";
import { SubjectSet } from "./type";

export const createSubjectSet = (subjectSet: SubjectSet, avatar: File) => {
    return request.post("/subject/set/create", {
        "name": subjectSet.name,
        "avatar": avatar,
    }, {
        headers: {
            "Content-Type": "multipart/form-data"
        },
        timeout: 60000
    });
}

export const getSubjectSetList = () => {
    return request.get("/subject/set/list");
}