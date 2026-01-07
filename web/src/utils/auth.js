// 单点登录地址
import {router} from "@/router/index.js";
import {logoutApi} from "@/api/auth.js";
import {Message} from "@arco-design/web-vue";

import {options} from '@web-tracing/vue3'

const extRoute = ["/login", "/register"];
const loginUrl = '/login?back=' + location.href.replace('/login', '/page');
// 单点注销地址
const logoutUrl = '/sso/signout?cn-tecgui=' + localStorage.getItem("cn-tecgui") + '&back=' + location.href;

/**
 * 登录
 */
export const handleLogin = () => {
    console.log(router.currentRoute.value)
    if(router.currentRoute.value.path !== '/') {
        Message.warning("未登录")
        setTimeout(()=>{
            window.location.href =loginUrl;
        },1000)
    }else{
        window.location.href =loginUrl;
    }
}

/**
 * 登录(移动)
 */
export const handleLoginM = () => {
    Message.warning("未登录")
    setTimeout(()=>{
        window.location.href = "/m" + loginUrl;
    },1000)
}

/**
 * 注销登录
 */
export const handleLogout = () => {
    logoutApi(logoutUrl).then(res => {
            Message.success(res.msg)
            setTimeout(() => {
                window.location.href = '/'
            }, 1500)
        }
    )
}

/**
 * 排除路由
 */
export const getExtPath = () => {
    return !extRoute.includes(router.currentRoute.value.path)
}

/**
 * 设置用户id
 */
export const setUserUUID = (data) => {
    if (!data) return;
    if (options && options.value) {
        options.value.userUuid = data;
    }
    try {
        localStorage.setItem('cn-user-uid', data);
    } catch (e) {
        console.warn('persist uid failed', e);
    }
}

/**
 * 获取用户id（本地缓存，用于埋点恢复）
 */
export const getUserUUID = () => {
    try {
        return localStorage.getItem('cn-user-uid');
    } catch (e) {
        return null;
    }
}