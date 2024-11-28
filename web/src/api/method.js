import {http} from "@/utils/http.js";

/**
 * 获取用户行为数据列表
 */
export const userMethodListAPI = async ({current:current,size:size}) => {
    return await http.get("/user/page/method/list",{current:current,size:size});
}