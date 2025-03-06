import request from "@/utils/request";

export const getSubjectSetList = () => {
    return request.get("/subject/set/list");
}