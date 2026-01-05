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
 * 删除用户API
 */
export const deleteUserAPI = async ({uid: uid}) => {
    return http.post("/sys/user/delete", {uid: uid})
}

/**
 * 获取用户目录类型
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

/**
 * 删除角色API
 */
export const deleteRoleAPI = async ({id: id}) => {
    return http.post("/sys/role/delete", {id: id})
}

/**
 * 上传文件
 */
export const uploadFileAPI = async (formData) => {
    return http.post("/file/upload", formData, {
        'Content-Type': undefined
    })
}

/**
 * 更新用户头像
 */
export const updateUserAvatarAPI = async (avatar) => {
    return http.post("/user/updateAvatar", {avatar: avatar})
}

/**
 * 获取预警列表
 */
export const getWarningListAPI = async () => {
    return http.get("/sys/warning/list")
}

/**
 * 处理预警
 */
export const handleWarningAPI = async (id, action) => {
    return http.post("/sys/warning/handle", {id, action})
}

/**
 * 获取预警大盘摘要
 */
export const getWarningSummaryAPI = async () => {
  return http.get("/sys/warning/summary")
}

/**
 * 获取用户画像列表（管理端）
 */
export const getUserProfileListAPI = async ({current, size}) => {
    return http.get("/sys/profile/list", {current, size})
}

/**
 * 获取用户画像详情（管理端）
 */
export const getUserProfileDetailAPI = async (userId) => {
    return http.get(`/sys/profile/detail/${userId}`)
}

/**
 * 获取用户画像摘要
 */
export const getUserProfileSummaryAPI = async () => {
  return http.get("/sys/profile/summary")
}

/**
 * 获取通知公告列表（管理端）
 */
export const getAnnouncementListAPI = async ({current, size}) => {
    return http.get("/sys/announcement/list", {current, size})
}

/**
 * 创建通知公告
 */
export const createAnnouncementAPI = async (data) => {
    return http.post("/sys/announcement/create", data)
}

/**
 * 删除通知公告
 */
export const deleteAnnouncementAPI = async (id) => {
    return http.post("/sys/announcement/delete", {}, {params: {id}})
}

/**
 * 更新通知公告
 */
export const updateAnnouncementAPI = async (data) => {
    return http.post("/sys/announcement/update", data)
}

