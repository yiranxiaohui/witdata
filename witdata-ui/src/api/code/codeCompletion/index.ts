import request from "@/utils/request"


export const getCodeSuggestions = async (codeContent: string) => {
    return request.post('/chat/codeComplete', {
        "codeText": codeContent
    }, {
        baseURL: "http://localhost:12800/oneapi"
    })
}

export const getSolveSuggestions = async (codeContent: string) => {
    return request.post('/chat/solve', {
        "messages": [{
            "role": "user",
            "content": codeContent
        }]
    }, {
        baseURL: "http://localhost:12800/oneapi"
    })
}