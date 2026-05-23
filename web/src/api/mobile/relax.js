import { http } from "@/utils/http";

/**
 * 提交心理测试并获取分析
 * @param {Object} data { testName, qaList: [{question, answer}] }
 */
export const analyzePsychTestAPI = (data) => {
    return http.post("/app/psych-test/analyze", data);
}
