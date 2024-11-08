import {http} from "@/utils/http.js";

export const pagesInfoListApi=async ({current:current,size:size})=>{
    return http.get("/page/list",{current:current,size:size})
}

/*
获取文章内容
 */
export const pageDetailAPI=async ({id:id})=>{
    return http.get("/page/detail",{id:id})
}

export const pageDeleteAPI=async ({id:id})=>{
    return await http.post("/page/delete",{id:id})
}