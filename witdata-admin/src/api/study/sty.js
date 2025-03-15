import request from "@/utils/request";

export const getSty1 = () => {
    return request.get("/api/students/findInfo");
}
