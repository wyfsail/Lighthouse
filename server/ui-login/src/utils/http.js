import axios from "axios";

const service = axios.create({
    baseURL: '/api',
    headers: {
        Accept: "*",
        "Content-Type": "application/x-www-form-urlencoded",
    },
})
service.interceptors.request.use((config) => {
    return config
})

service.interceptors.response.use((response) => {
    return response.data
})
export const http = {
    get(url, params, headers) {
        const config = {
            method: 'GET',
            url: url,
            headers: headers,
            params: params ? params : {}
        }
        return service(config)
    },
    post(url, data, headers) {
        const config = {
            method: 'POST',
            url: url,
            data: data,
            headers: headers
        }
        return service(config)
    }
}

const paramsStr = window.location.search
export const params = new URLSearchParams(paramsStr)