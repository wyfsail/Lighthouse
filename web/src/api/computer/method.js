import {http} from "@/utils/http.js";

/**
 * 获取用户行为数据列表
 */
export const userMethodListAPI = async ({current: current, size: size}) => {
    return await http.get("/user/page/method/list", {current: current, size: size});
}

/**
 * 根据id获取文章信息
 */
export const pageMethodListAPI = async ({current: current, size: size, page: pageId}) => {
    return await http.get("/sys/analysis/method/user/page", {current: current, size: size, page: pageId});
}

/**
 * 文章用户行为汇总
 */
export const distributionAPI = async ({page: pageId}) => {
    return await http.get("/sys/analysis/method/page/distribution", {page: pageId});
}

/**
 * 文章情感分析
 */
export const emotionAPI = async ({id: id}) => {
    return await http.get("/ai/coze/emotion", {id: id});
}