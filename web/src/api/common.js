import {http} from "@/utils/http.js";

/**
 * @Description 获取评论列表
 */
export const commentsInfoListApi = async ({current: current, size: size}) => {
    return http.get("/comments/list", {current: current, size: size})
}

/**
 获取文章评论列表
 */
export const pageListApi = async ({id: id}) => {
    return http.get("/common/pageList", {id: id})
}

/**
 删除评论
 */
export const commentsDelete = async ({id: id}) => {
    return await http.get("/common/delete", {id: id})
}

/**
 * 点赞
 */
export const appThumbsUpAPI = async (data) => {
    return http.post("/app/thumbsUp/add", data)
}