/**
 * 此处可直接引用自己项目封装好的 axios 配合后端联调
 */
import {http} from "@/utils/http.js";


//获取验证图片  以及token
export function reqGet(data) {
    return http.get('/auth/captcha/get', data).then(res => {
        return res.data;
    })
}

//滑动或者点选验证
export function reqCheck(data) {
    return http.post('/auth/captcha/check', data).then(res => {
        return res.data
    })
}


