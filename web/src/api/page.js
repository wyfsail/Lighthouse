import {http} from "@/utils/http.js";

export const pagesInfoListApi=async ({current:current,size:size})=>{
    return http.get("/page/list",{current:current,size:size})
}

export const pageDelete=async ({id:id})=>{
    return await http.get("/page/delete",{id:id})
}