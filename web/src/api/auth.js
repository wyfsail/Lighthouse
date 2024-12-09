import {http} from "@/utils/http";
import {setUserUUID} from "@/utils/auth.js";

/**
 * @description 登录判断
 */
export const isLoginApi = async (data) => {
    return await http.get("/sso/isLogin", data).then(res => {
        if (res.code === 200 && res.data.isLogin) {
            setUserUUID(res.data.uid);
        }
        return res;
    });
}

/**
 * @description ticket登录
 */
export const doLoginByTicket = async (ticket) => {
    return await http.get("/sso/doLoginByTicket", {ticket: ticket});
}

/**
 * @description 获取认证中心地址
 */
export const goSsoAuthUrl = async () => {
    return await http.get("/sso/getSsoAuthUrl", {clientLoginUrl: location.href});
}

/**
 * @description 退出登录请求
 */
export const logoutApi = async () => {
    return await http.get("/sso/logout");
}

/**
 * @description 退出登录请求
 */
export const getUserInfo = async (data) => {
    return await http.get("/user/userinfo", data);
}

