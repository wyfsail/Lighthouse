import {http} from "@/utils/http.js"
import {generateRandomKey,sm4Encrypt} from "@/utils/data.js";

export const putKeyApi = (store) => {
    let data=generateRandomKey()
    let key=store.key
    let enData=sm4Encrypt(JSON.stringify({key:data}),key)
    return http.put("/key/put",enData)
}