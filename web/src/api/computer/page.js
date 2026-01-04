import {http} from "@/utils/http.js";

/**
 * 文章信息列表
 */
export const pagesInfoListApi = async ({current: current, size: size}) => {
    return http.get("/page/list", {current: current, size: size})
}

/**
 * 获取文章内容
 */
export const pageDetailAPI = async ({id: id}) => {
    return http.get("/page/detail", {id: id})
}

/**
 * 删除文章
 */
export const pageDeleteAPI = async ({id: id}) => {
    return await http.post("/page/delete", {id: id})
}

/**
 * 页面行为分析
 */
export const pageMethodAPI = async (data) => {
    return await http.post("/user/page/method/add", data)
}

/**
 * 获取文章话题列表
 */
export const pageTopicListAPI = async () => {
    return await http.get("page/topic/list")
}
/**
 * 新增文章话题
 */
export const addTopicAPI = async (data) => {
    return await http.post("/page/topic/add", data)
}
/**
 * 删除文章话题
 */
export const deleteTopicAPI = async ({id: id}) => {
    return await http.post("/page/topic/delete", {id: id})
}

/**
 * 获取文章类型列表
 */
export const pageTypeListApi = async () => {
    return await http.get("/page/type/list")
}
/**
 * 新增文章类型
 */
export const addTypeAPI = async (data) => {
    return await http.post("/page/type/add", data)
}
/**
 * 删除文章类型
 */
export const deleteTypeAPI = async ({id: id}) => {
    return await http.post("/page/type/delete", {id: id})
}