import {http} from "@/utils/http.js";

/**
 * @description 新增帖子
 */
export const addPageApi= (data) => {
    return http.post("/page/add",data)
}

/**
 * @description 首页帖子列表
 */
export const homePageListApi=()=>{
    return http.get("/page/home")
}

/**
 * @description 帖子详情
 */
export const pageDetailApi=(data)=>{
    return http.get("/page/detail",data)
}