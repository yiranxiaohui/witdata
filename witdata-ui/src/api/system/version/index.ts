import request from "@/utils/request"
import { Blob } from "buffer"
import { writeFileSync } from "fs"

export const checkUpdate = (version: string) => {
    return request.get("/system/version/check", {
        params: {
            'version': version
        }
    })
}

export const uploadVersion = (versionFile: string) => {
    return request.get("/system/version/upload", {
        params: {
            'versionFile': versionFile
        }
    })
}

export const getLatestVersion = () => {
    return request.get("/system/version/latest");
}