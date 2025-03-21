import { getApiUrl } from "@/api/assistant"
import request from "@/utils/request"


export const getCodeSuggestions = async (codeContent: string) => {
    return request.post(getApiUrl('/chat/codeComplete'), {
        "codeText": codeContent
    })
}