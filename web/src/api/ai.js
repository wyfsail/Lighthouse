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

// ==================== 新增 AI 内容生成接口 ====================

/**
 * 生成单个标题
 * @param data { content: string }
 */
export const generateTitleAPI = (data) => {
    return http.post("/ai/generate/title", data)
}

/**
 * 生成多个标题供选择
 * @param data { content: string }
 */
export const generateMultipleTitlesAPI = (data) => {
    return http.post("/ai/generate/title/multiple", data)
}

/**
 * 润色内容
 * @param data { content: string }
 */
export const polishContentAPI = (data) => {
    return http.post("/ai/generate/polish/content", data)
}

/**
 * 扩写内容
 * @param data { content: string }
 */
export const expandContentAPI = (data) => {
    return http.post("/ai/generate/expand/content", data)
}