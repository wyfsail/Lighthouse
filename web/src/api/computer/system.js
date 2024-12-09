/*
 * @Author: lin 3186513948@qq.com
 * @Date: 2024-10-28 21:11:44
 * @LastEditors: lin 3186513948@qq.com
 * @LastEditTime: 2024-11-11 13:22:56
 * @FilePath: \Web\src\api\system.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import {http} from "@/utils/http.js"

export const userInfoListApi = async ({current: current, size: size}) => {
    return http.get("/sys/user/infoList", {current: current, size: size})
}

/**
 获取用户角色列表
 */
export const getRoleListAPI = async () => {
    return http.get("/sys/config/role")
}
/**
 获取用户类型列表
 */
export const getTypeListAPI = async () => {
    return http.get("/sys/config/type")
}

/**
 修改用户角色API
 */
export const updateUserRoleApi = async ({userId: userId, roleId: roleId}) => {
    return http.post("/sys/user/updateRole", {userId: userId, roleId: roleId})
}
/**
 修改用户类型API
 */
export const updateUserTypeApi = async ({userId: userId, typeId: typeId}) => {
    return http.post("/sys/user/updateType", {userId: userId, typeId: typeId})
}

/**
 获取用户目录类型
 */
export const userMenuList = async () => {
    return http.get("/user/menu")
}

/**
 获取用户公共信息
 */
export const getPublicInfoAPI = async () => {
    return http.get("/sys/user/publicInfo")
}

/**
 获取菜单权限树
 */
export const getRoleTree = async () => {
    return http.get("/sys/role/tree")
}


