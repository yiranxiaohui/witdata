import request from "@/utils/request";

export const getCommunityList = () => {
    return request.get("/community/list");
}

export const getUserCommunityList = () => {
    return request.get("/community/user/list");
}

export const uploadCommunityImage = (image: File) => {
    return request.post("/community/image/upload", {
        "image": image
    }, {
        headers: {
            "Content-Type": "multipart/form-data"
        },
        timeout: 60000
    })
}