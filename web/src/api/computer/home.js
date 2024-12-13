import {http} from "@/utils/http.js";

/**
 * 用户分布数
 */
export const distributionAPI = ()=>{
    return http.get("/sys/analysis/method/user/distribution")
}