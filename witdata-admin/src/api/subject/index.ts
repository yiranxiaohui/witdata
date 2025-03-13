import request from "@/utils/request";

export const getSubjectList = () => {
    return request.get("/subject/set/list");
}