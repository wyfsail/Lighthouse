import {http} from "@/utils/http.js";

/**
 获取菜单权限树
 */
export const getRoleTree = async () => {
    return http.get("/sys/role/tree")
}

/**
 * 更新角色权限
 */
export const updateRole = async (data) => {
    return http.post("/sys/role/update", data)
}