import {http} from "@/utils/http.js";

/**
 * 获取用户日志信息
 */
export const sysLogListAPI = async ({current: current, size: size}) => {
    return http.get("/sys/log/list", {current: current, size: size})
}