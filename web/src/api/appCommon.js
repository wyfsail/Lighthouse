import {http} from "@/utils/http.js";

/**
 * @description 新增帖子
 */
export const addCommonApi= (data) => {
    return http.post("/common/add",data)
}