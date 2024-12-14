import {http} from "@/utils/http.js"

/**
 * 城市信息
 */
export const cityInfo = () => {
    return http.post("/ai/coze/city")
}

/**
 * 标题生成文章
 * @param data
 */
export const titleContentAPI = (data) => {
    return http.post("/ai/coze/content", data)
}
/**
 * 获取智能体token
 */
export const appKeyAPI = () => {
    return http.get("/ai/coze/key")
}

/**
 * 获取用户特征
 */
export const getUserAPI = () => {
    return http.get("/ai/data/user")
}

/**
 * 获取霸凌分析结果
 */
export const getBullyingAPI = () => {
    return http.get("/ai/data/user")
}