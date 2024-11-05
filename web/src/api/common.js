import {http} from "@/utils/http.js";

export const commentsInfoListApi=async ({current:current,size:size})=>{
    return http.get("/common/list",{current:current,size:size})
}

export const pageListApi=async ({id:id})=>{
    return http.get("/common/pageList",{id:id})
}

export const commentsDelete=async ({id:id})=>{
    return await http.get("/common/delete",{id:id})
}