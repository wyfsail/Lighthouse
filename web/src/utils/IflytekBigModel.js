import CryptoJS from "crypto-js";
import {ref} from "vue";
import {Message} from "@arco-design/web-vue";

export const loading=ref(false)
const APPID = "94444a06";
const API_SECRET = "ZjE3YTdkNWQyNGU5ZDlhZDQ3MDE5MjI2";
const API_KEY = "a4e7eead9b80e6f4a76a694794c489fe";
export const outPutValue = ref("");
const WS = ref();
const params = ref({
    header: {
        app_id: APPID,
        uid: "fd3f47e4-d",
    },
    parameter: {
        chat: {
            domain: "general",
            temperature: 0.5,
            max_tokens: 1024,
        },
    },
    payload: {
        message: {
            text: [],
        },
    },
});

//链接地址拼接
const getWebsocketUrl = () => {
    return new Promise((resolve) => {
        let apiKey = API_KEY;
        let apiSecret = API_SECRET;
        let url = "wss://spark-api.xf-yun.com/v1.1/chat";
        let host = location.host;
        let date = new Date().toGMTString();
        let algorithm = "hmac-sha256";
        let headers = "host date request-line";
        let signatureOrigin = `host: ${host}\ndate: ${date}\nGET /v1.1/chat HTTP/1.1`;
        let signatureSha = CryptoJS.HmacSHA256(signatureOrigin, apiSecret);
        let signature = CryptoJS.enc.Base64.stringify(signatureSha);
        let authorizationOrigin = `api_key="${apiKey}", algorithm="${algorithm}", headers="${headers}", signature="${signature}"`;
        let authorization = btoa(authorizationOrigin);
        url = `${url}?authorization=${authorization}&date=${date}&host=${host}`;
        resolve(url);
    });
};

//创建链接
function connectWebSocket(text) {
    return getWebsocketUrl().then((url) => {
        if ("WebSocket" in window) {
            WS.value = new WebSocket(url);
        } else if ("MozWebSocket" in window) {
            WS.value = new MozWebSocket(url);
        } else {
            Message.warning("浏览器不支持WebSocket");
            return;
        }
        WS.value.onopen = () => {
            webSocketSend(text);
        };
        WS.value.onmessage = (e) => {
            result(e.data);
        };
        WS.value.onerror = () => {
            clearTimeout(playTimeout);
            Message.error("参数错误");
            console.error(`详情查看：${encodeURI(url.replace("wss:", "https:"))}`);
        };
        WS.value.onclose = () => {
        };
    });
}

export function webSocketSend(text) {
    params.value.payload.message.text.push({
        role: "user",
        content: text,
    });
    WS.value.send(JSON.stringify(params.value));
}

export function start(text) {
    connectWebSocket(text.data).then(() => {
    });
}

const result = (resultData) => {
    let jsonData = JSON.parse(resultData);
    if(jsonData.payload.choices.text[0].role === undefined && jsonData.payload.choices.text[0].role !== "user"){
        loading.value=false
    }
    if (
        jsonData.payload.choices.text[0].role !== "user" &&
        jsonData.payload.choices.text[0].role !== undefined
    ) {
        outPutValue.value =
            outPutValue.value + jsonData.payload.choices.text[0].content;
    }
};