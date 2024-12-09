import {http} from "@/utils/http.js"

export const wordCloudAPI = () => {
    return http.get("/visualization/home/word")
}

export const genderNumberAPI = () => {
    return http.get("/visualization/home/gender")
}