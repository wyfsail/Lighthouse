import {http} from '@/utils/http.js'

export const myMessageListAPI = () => {
    return http.get("/message/my/list")
}