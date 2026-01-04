/*
 * @Author: lin 3186513948@qq.com
 * @Date: 2024-10-10 12:33:29
 * @LastEditors: lin 3186513948@qq.com
 * @LastEditTime: 2024-11-11 15:18:25
 * @FilePath: \Web\src\utils\http.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
import axios from "axios";
import {random, sm4Encrypt, sm4Decrypt} from "@/utils/data";

/**
 * @description axios基础配置
 * @type {axios.AxiosInstance}
 */
const request = axios.create({
    baseURL: "/api",
    timeout: 30000,
    headers: {
        "Content-Type": "application/x-www-form-urlencoded; charset=UTF-8",
        "cn-tecgui": localStorage.getItem("cn-tecgui"),
        "Access-Control-Allow-Origin": "*",
        'Accept': 'application/json',
    },
    responseType: "json",
});

/**
 * @description axios请求前拦截器
 */
request.interceptors.request.use((config) => {
    //数据加密
    // if (config.method === "post") {
    //   console.log(config.method);
    //   let data = sm4Encrypt(JSON.stringify(config.data), random.value);
    //   console.log(data);
    //   config.data = JSON.stringify({
    //     key: true,
    //     text: data,
    //   });
    // }
    // if (config.url === "/key/put") {
    //   config.data = JSON.stringify({
    //     key: true,
    //     text: config.data,
    //   });
    // }
    return config;
});

/**
 * @description axios请求后拦截器
 */
request.interceptors.response.use((response) => {
    //数据加密
    // let data = sm4Decrypt(response.data.text, random.value);
    // console.log(JSON.parse(data))
    // return JSON.parse(data);
    return response.data
});

/**
 * @description 封装http对象包含GET与POST方法
 */
export const http = {
    get: (url, data) => {
        return request.request({
            url: url,
            method: "GET",
            params: data,
        });
    },
    post: (url, data, headers = {}) => {
        return request.request({
            url: url,
            method: "POST",
            data: data,
            headers: {
                "Content-Type": "application/json;charset=UTF-8",
                ...headers
            },
        });
    },
    put: (url, data) => {
        return request.request({
            url: url,
            method: "PUT",
            data: data,
            headers: {
                "Content-Type": "application/json;charset=UTF-8",
            },
        });
    },
};
