import {http} from "@/utils/http.js";

/**
 * 获取树洞列表
 */
export function getTreeHoleList() {
  return http.get('/app/tree-hole/list');
}

/**
 * 发布树洞
 * @param {Object} data { content: string, type: string }
 */
export function publishTreeHole(data) {
  return http.post('/app/tree-hole/publish', data);
}

/**
 * 获取每日鸡汤
 */
export function getDailySoup() {
  return http.get('/app/tree-hole/daily-soup');
}
