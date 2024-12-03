import {http} from "@/utils/http.js"

export const cityInfo=()=>{
    return http.post("/ai/coze/city")
}