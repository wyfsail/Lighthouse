import {http} from "@/utils/http.js"

/**
 * 词云接口
 */
export const wordCloudAPI = () => {
    return http.get("/visualization/home/word")
}
/**
 *性别接口
 */
export const genderNumberAPI = () => {
    return http.get("/visualization/home/gender")
}
/**
 *身体类型（体重）接口
 */
export const bodyAPI = () => {
    return http.get("/visualization/home/body")
}
/**
 *年龄数据接口
 */
export const ageGroupAPI = () => {
    return http.get("/visualization/home/ageGroup")
}
/**
 *受帮助次数影响接口
 */
export const kindnessAPI = () => {
    return http.get("/visualization/home/kindness")
}
/**
 * 受不同类型分析比例
 */
export const multipleAPI = () => {
    return http.get("/visualization/home/multiple")
}

/**
 * 数据总量
 */
export const dataNumberAPI=()=>{
    return http.get("/visualization/home/dataNumber")
}

/**
 * 数据总量
 */
export const eventNumberAPI=()=>{
    return http.get("/visualization/home/eventNumber")
}

/**
 * 数据总量
 */
export const logNumberAPI=()=>{
    return http.get("/visualization/home/logNumber")
}

