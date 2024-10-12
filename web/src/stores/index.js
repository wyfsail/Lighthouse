import {defineStore} from "pinia";
import {ref} from "vue";

/**
 * @description 定义store
 */
export const useDataStore=defineStore("users", ()=>{
    /**
     * @description token信息
     */
    const token=ref("")
    /**
     * @description 移动端主页激活菜单信息
     */
    const mobilePageMenu=ref("")
    return {
        token,
        mobilePageMenu
    }
})