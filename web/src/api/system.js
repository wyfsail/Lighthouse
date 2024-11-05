import {http} from "@/utils/http.js"

export const userInfoListApi=async ({current:current,size:size})=>{
    return http.get("/sys/userInfoList",{current:current,size:size})
}

export const updateUserTypeApi=async ({userId:userId,typeId:typeId})=>{
    return http.post("/sys/updateUserType",{userId:userId},{typeId:typeId})
}

export const updateUserRoleApi=async ({userId:userId,roleId:roleId})=>{
    return http.post("/sys/updateUserRole",{userId:userId,roleId:roleId})
}

export const userMenuList=()=>{
    return http.get("/sys/user/menu")
}



