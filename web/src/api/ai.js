import {http} from "@/utils/http.js"

export const cityInfo = () => {
    return http.post("/ai/coze/city")
}

export const titleContentAPI = (data) => {
    return http.post("/ai/coze/content", data)
}