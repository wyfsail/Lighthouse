import {http} from "@/utils/http.js";

/**
 获取菜单权限树
 */
export const getRoleTree=async ()=>{
    return http.get("/sys/role/tree")
}