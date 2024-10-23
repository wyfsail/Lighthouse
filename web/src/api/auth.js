import {http} from "@/utils/http.js";
/**
 * @description 登录请求
 */
const loginApi=async (data) => {
    return await http.post("/auth/login", data);
}
/**
 * @description 注册请求
 */
const signApi=async (data) => {
    return await http.post("/auth/sign", data);
}

export const isLoginApi=async (data) => {
    return await http.get("/sso/isLogin", data);
}

export const doLoginByTicket=async (ticket) => {
    return await http.post("/sso/doLoginByTicket", {ticket:ticket});
}

export const goSsoAuthUrl=async () => {
    return await http.get("/sso/getSsoAuthUrl", {clientLoginUrl: location.href});
}

export const logout=async (data) => {
    return await http.get("/sso/logout", data);
}

