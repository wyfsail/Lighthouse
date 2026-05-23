import {http} from "@/utils/http.js";

/**
 * 发起视频通话（由后端调用智谱 provided 模型，返回文本脚本）
 * @param {Object} data { message: string }
 */
export const startVideoCallAPI = (data) => {
  return http.post("/app/ai/video/call", data);
};

