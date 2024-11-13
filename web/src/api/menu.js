import {http} from "@/utils/http.js";

/**
 获取菜单列表
 */
export const getMenuList=async ()=>{
    return http.get("/sys/menu/list")
}

/**
 新增菜单
 */
export const addMenuAPI=async({sysMenu:sysMenu})=>{
    return http.post("/sys/menu/add",{sysMenu:sysMenu})
}

/**
 更新菜单
 */
export const updateMenuAPI=async({id:id})=>{
    return http.post("/sys/menu/update", {id:id})
}