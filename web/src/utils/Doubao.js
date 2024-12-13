import axios from "axios";
import {ref} from "vue";

/**
 * 密钥
 * @type {string}
 */
const apiKey="491b9c84-9eab-46a2-b965-c699e077d2e9"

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
    historyList.value.push(data.choices[0].message)
}

const doubao=(data)=>{
    return axios.post("/doubao/v3/chat/completions",data,{
        headers:{
            "Content-type": "application/json",
            "Authorization": `Bearer ${apiKey}`,
            "Access-Control-Allow-Origin":"*"
        }
    })
}
/**
 * 发送消息
 * @param content
 */
export const sendMessage=(content)=>{
    load.value=true
    const data={
        model: "ep-20241213210416-jdf48",
        stream: false,
        messages: historyList.value
    }
    data.messages.push({"role": "user", "content": content})
    doubao(data).then(res=>{
        console.log(res.data)
        messageResult(res.data)
        load.value=false
    }).catch(err=>{
        load.value=false
        console.log(err)
    })
}