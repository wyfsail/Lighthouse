const service = axios.create({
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
const http = {
    get(url, params) {
        const config = {
            method: 'GET',
            url: url,
            params: params ? params : {}
        }
        return service(config)
    },
    post(url, data) {
        const config = {
            method: 'POST',
            url: url,
            data: data
        }
        return service(config)
    }
}

const paramsStr = window.location.search
const params = new URLSearchParams(paramsStr)