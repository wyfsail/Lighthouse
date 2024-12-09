import {http} from "@/utils/http.js";

/**
 * @description 新增帖子
 */
export const addPageApi = (data) => {
    return http.post("/page/add", data)
}

/**
 * @description 新增帖子
 */
export const homePageListApi = (data) => {
    return http.get("/page/home", data)
}

/**
 * @description 新增帖子
 */
export const pageDetailApi = (data) => {
    return http.get("/page/detail", data)
}

/**
 * @description 我的帖子
 */
export const myPageApi = (data) => {
    return http.get("/page/myPageList", data)
}

/**
 * @description 帖子话题
 */
export const pageTopicListAPI = () => {
    return http.get("/page/topic/list")
}

/**
 * @description 帖子分类
 */
export const pageTypeListAPI = () => {
    return http.get("/page/type/list")
}