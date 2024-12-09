import {http} from "@/utils/http.js";

/**
 获取菜单列表
 */
export const getMenuList = async () => {
    return http.get("/sys/menu/list")
}

/**
 新增菜单
 */
export const addMenuAPI = async (data) => {
    return http.post("/sys/menu/add", data)
}

/**
 更新菜单
 */
export const updateMenuAPI = async (data) => {
    return http.post("/sys/menu/update", data)
}

/**
 * 删除菜单
 */

export const deleteMenuAPI = async ({id: id}) => {
    return http.post("/sys/menu/delete", {id: id})
}