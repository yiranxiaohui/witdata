import { getApiUrl } from "@/api/assistant"
import request from "@/utils/request"
import { AxiosRequestConfig } from "axios"


export const getCodeSuggestions = async (codeContent: string) => {
    return request.post(getApiUrl('/chat/codeComplete'), {
        "codeText": codeContent
    })
}