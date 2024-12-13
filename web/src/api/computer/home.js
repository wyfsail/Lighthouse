import {http} from "@/utils/http.js";

/**
 * 用户分布数
 */
export const distributionAPI = ()=>{
    return http.get("/sys/analysis/method/user/distribution")
}

/**
 * 七日内数据列表
 */
export const weeklyCommentsAPI = ()=>{
    return http.get("/sys/analysis/weekly/comments")
}