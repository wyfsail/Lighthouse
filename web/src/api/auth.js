import {http} from "@/utils/http.js";
/**
 * @description 登录请求
 */
const login=async (data) => {
    return await http.post("auth/login", data);
}
/**
 * @description 注册请求
 */
const sign=async (data) => {
    return await http.post("auth/sign", data);
}