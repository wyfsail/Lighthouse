import {sm4 as SM4} from 'gm-crypt';
import {ref} from 'vue';

export const random = ref("")

// 生成随机密钥
export function generateRandomKey() {
    const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
    let key = '';
    for (let i = 0; i < 16; i++) {
        key += chars.charAt(Math.floor(Math.random() * chars.length));
    }
    random.value = key;
    return key;
}

// 使用SM4加密数据
export function sm4Encrypt(data, key) {
    let sm4Config = {
        key: key,
        mode: "cbc",
        iv: import.meta.env.VITE_SM4_IV || "your_sm4_iv",
        cipherType: "base64"
    };
    let sm4 = new SM4(sm4Config);
    return sm4.encrypt(data);
}

// 使用SM4解密数据
export function sm4Decrypt(cipherText, key) {
    let sm4Config = {
        key: key,
        mode: "cbc",
        iv: import.meta.env.VITE_SM4_IV || "your_sm4_iv",
        cipherType: "base64"
    };
    let sm4 = new SM4(sm4Config);
    return sm4.decrypt(cipherText);
}

function arrayToHex(array) {
    return Array.from(array, byte => byte.toString(16).padStart(2, '0')).join('');
}

const isValidKey = (key) => {
    const regex = /^[A-Za-z0-9]{16}$/;
    return regex.test(key);
}