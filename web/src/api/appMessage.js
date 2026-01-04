import {http} from '@/utils/http.js'

export const myMessageListAPI = () => {
    return http.get("/message/my/list")
}

/**
 * 获取最新通知公告（移动端）
 */
export const getLatestAnnouncementsAPI = (limit = 5) => {
    return http.get("/sys/announcement/latest", {limit})
}