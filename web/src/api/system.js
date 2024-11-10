import {http} from "@/utils/http.js"

export const userInfoListApi=async ({current:current,size:size})=>{
    return http.get("/sys/userInfoList",{current:current,size:size})
}

/*
获取用户角色类型列表
 */
export const getRoleListAPI=async ()=>{
    return http.get("/sys/config/role")
}
export const getTypeListAPI=async ()=>{
    return http.get("/sys/config/type")
}

/*
修改用户角色API
 */
export const updateUserRoleApi=async ({userId:userId,roleId:roleId})=>{
    return http.post("/sys/updateUserRole",{userId:userId,roleId:roleId})
}
/*
修改用户类型API
 */
export const updateUserTypeApi=async ({userId:userId,typeId:typeId})=>{
    return http.post("/sys/updateUserType",{userId:userId,typeId:typeId})
}

export const userMenuList=()=>{
    return http.get("/sys/user/menu")
}

export const getPublicInfoAPI = async () => {
    return http.get("/sys/user/publicInfo")
}



