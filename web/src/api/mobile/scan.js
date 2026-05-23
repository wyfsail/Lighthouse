import { http } from "@/utils/http";

/**
 * 扫描二维码
 * @param {String} uid 
 * @param {String} timeout 
 */
export const scanQrCodeAPI = (uid, timeout) => {
    return http.get("/qr/sse/scan", { uid, timeout });
}

/**
 * 确认登录
 * @param {String} uid 
 * @param {String} timeout 
 * @param {String} token 
 */
export const confirmQrLoginAPI = (uid, timeout, token) => {
    return http.get("/qr/sse/confirm", { uid, timeout, token });
}
