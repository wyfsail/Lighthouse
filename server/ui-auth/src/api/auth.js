import {http} from "@/utils/http.js";

export const roleApi = () => {
    return http.get("/auth/sys/role")
}
export const menuApi = () => {
    return http.get("/auth/sys/menu")
}
export const userInfoApi = () => {
    return http.get("/auth/getUserInfo")
}
export const logoutApi = () => {
    return http.get("/sso/signout")
}
export const isLoginApi = () => {
    return http.get("/sso/isLogin")
}
export const updateUserInfoApi = (data) => {
    return http.post("/auth/updateUserInfo", data)
}