import {http} from "@/utils/http.js";
import {ref} from "vue";

/**
 * 密钥
 * @type {string}
 */
const apiKey=import.meta.env.VITE_DOUBAO_API_KEY || "your_doubao_api_key"

/**
 * 历史消息
 */
export const historyList=ref([])

/**
 * 加载状态
 */
export const load=ref(false)

/**
 * 消息处理
 * @param data
 */
const messageResult=(data)=>{
    historyList.value.push(data)
}

const doubao=(data)=>{
    return http.get("/ai/data/doubao",data)
}
/**
 * 发送消息
 * @param content
 */
export const sendMessage=(content)=>{
    load.value=true
    const data={"role": "user", "content": content}
    historyList.value.push({"role": "user", "content": content})
    doubao(data).then(res=>{
        console.log(res.data)
        messageResult(res.data)
        load.value=false
    }).catch(err=>{
        load.value=false
        console.log(err)
    })
}