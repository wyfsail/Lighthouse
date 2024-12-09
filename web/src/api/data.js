import {http} from "@/utils/http.js";

/**
 * 获取用户分布数
 */
export const userDistributionAPI = async () => {
    return http.get("/sys/analysis/method/user/distribution")
}