import {http} from "@/utils/http.js";

/**
 * @description 新增帖子
 */
export const addPageApi= (data) => {
    return http.post("/page/add",data)
}