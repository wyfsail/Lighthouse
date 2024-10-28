// 单点登录地址
import {router} from "@/router/index.js";
const extRoute=["/login","/register"];
const loginUrl =  '/login?back=' + location.href.replace('/login', '');
// 单点注销地址
const logoutUrl ='/api/sso/logout?cn-tecgui=' + localStorage.getItem("cn-tecgui") + '&back=' + location.href+"login";

/**
 * 登录
 */
export const handleLogin=()=>{
    window.location.href = loginUrl;
}

/**
 * 注销登录
 */
export const handleLogout = () => {
    window.location.href = logoutUrl;
}

/**
 * 排除路由
 */
export const getExtPath=()=>{
    return !extRoute.includes(router.currentRoute.value.path)
}