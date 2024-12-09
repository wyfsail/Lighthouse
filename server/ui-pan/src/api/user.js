import {http} from "@/utils/http.js"
import {router} from "@/router/index.js";
import {ElMessage} from "element-plus";

export const loginApi = (data) => {
    return http.post("/v1/auth/login", data, {
        'Content-Type': 'application/json;charset=UTF-8'
    })
}

export const loginCheckApi = () => {
    return http.get("/v1/auth/loginCheck").then(res => {
        if (res.code === 200) {
            return true
        } else if (res.code === 401) {
            ElMessage.error(res.msg)
            router.replace('/login')
            return false
        } else {
            ElMessage.error(res.msg)
            router.replace('/login')
            return false
        }
    })
}