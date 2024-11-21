import {http} from "@/utils/http.js";

/**
 * @description 新增帖子
 */
export const addPageApi= (data) => {
    return http.post("/page/add",data)
}

/**
 * @description 新增帖子
 */
export const homePageListApi= (data) => {
    return http.get("/page/home",data)
}

/**
 * @description 新增帖子
 */
export const pageDetailApi= (data) => {
    return http.get("/page/detail",data)
}

/**
 * @description 我的帖子
 */
export const myPageApi= (data) => {
    return http.get("/page/myPageList",data)
}