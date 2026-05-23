import {defineStore} from "pinia";
import {ref} from "vue";

/**
 * @description 定义store
 */
export const useDataStore = defineStore("users", () => {
    /**
     * @description token信息
     */
    const token = ref("")
    /**
     * @description 用户信息
     */
    const user = ref({
        age: 0,
        area: "",
        avatar: "",
        description: "",
        email: "",
        id: "null",
        nickName: "",
        phone: "",
        role: "",
        sex: "",
        type: "",
        uid: null,
        userName: ""
    })
    /**
     * @description 全局加载
     */
    const loading = ref(false);
    /**
     * @description 随机值
     */
    const key = import.meta.env.VITE_SM4_KEY || "your_sm4_key"
    /**
     * @description 随机值
     */
    const random = ref()
    /**
     * @description 移动端主页激活菜单信息
     */
    const mobilePageMenu = ref("mobile-homepage")
    /**
     * @description 移动端主页激活菜单信息
     */
    const mobileMessage = ref(0)
    /**
     * @description 设置用户信息
     */
    const setUser = (data) => {
        user.value = data
    }
    /**
     * @description 设置随机值
     */
    const setRandom = (data) => {
        random.value = data
    }
    /**
     * @description 设置移动端菜单
     */
    const setMobilePageMenu = (data) => {
        mobilePageMenu.value = data
    }
    /**
     * @description 设置移动端菜单
     */
    const setMobileMessage = (data) => {
        mobileMessage.value = data
    }
    /**
     * @description 设置全局加载
     */
    const setLoading = (data) => {
        loading.value = data
    }
    return {
        user,
        key,
        token,
        mobilePageMenu,
        mobileMessage,
        loading,
        setLoading,
        setMobilePageMenu,
        setRandom,
        setUser,
        setMobileMessage
    }
})