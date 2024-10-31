import {http} from "@/utils/http.js"

export const userInfoListApi=async ({current:current,size:size})=>{
    return http.get("/sys/userInfoList",{current:current,size:size})
}

export const userMenuList=()=>{
    return http.get("/sys/user/menu")
}

// export const appPagesListAPI=async ({current:current,size:size})=>{
//     return http.get("/page/",{current:current,size:size})
// }
// export const appPagesList = ()=>{
//     return http.get("/page/list")
// }
