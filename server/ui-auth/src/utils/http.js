import axios from 'axios';

/**
 * @description axios基础配置
 * @type {axios.AxiosInstance}
 */
const request = axios.create({
    baseURL: "/",
    timeout: 5000,
    headers: {
        "Content-Type": "application/x-www-form-urlencoded; charset=UTF-8",
        "cn-tecgui": localStorage.getItem("cn-tecgui"),
    }
})

/**
 * @description axios请求前拦截器
 */
request.interceptors.request.use(config => {
    return config;
})

/**
 * @description axios请求后拦截器
 */
request.interceptors.response.use(response => {
    return response.data;
})

/**
 * @description 封装http对象包含GET与POST方法
 */
export const http = {
    get: (url, data) => {
        return request.request({
            url: url,
            method: 'GET',
            params: data
        });
    },
    post: (url, data) => {
        return request.request({
            url: url,
            method: 'POST',
            data: data
        })
    }
}