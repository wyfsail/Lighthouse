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
    const user=ref({})
    /**
     * 公钥
     */
    const key="9VFi16yIChCv0aD5"
    const random=ref()
    const setRandom=(data)=>{
        random.value=data
    }
    /**
     * @description 移动端主页激活菜单信息
     */
    const mobilePageMenu=ref("")
    const setUser=(data)=>{
        user.value=data
    }
    return {
        ref,
        setRandom,
        setUser,
        user,
        key,
        token,
        mobilePageMenu
    }
})