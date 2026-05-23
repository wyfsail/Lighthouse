import {http} from "@/utils/http.js";

/**
 * AI 陪伴聊天
 * @param {Object} data { message: string, role: string, customPrompt: string }
 */
export function chatWithCompanion(data) {
  return http.post('/app/ai/companion/chat', data);
}
