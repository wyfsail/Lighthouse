import {defineStore} from "pinia";
import {ref} from "vue";

export const useSysStore = defineStore("system", () => {
    const menus = ref([])
    const role = ref([])
    const user = ref({})

    const setMenu = (data) => {
        menus.value = data
    }
    const setUserRole = (data) => {
        role.value = data
    }
    const setUserInfo = (data) => {
        user.value = data
    }
    const setUserAvatar = (url) => {
        user.value.avatar = url
    }
    return {
        menus,
        role,
        setUserRole,
        setMenu,
        user,
        setUserInfo,
        setUserAvatar
    }
})