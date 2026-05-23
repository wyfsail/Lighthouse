import { http } from "@/utils/http";

/**
 * 上报游戏记录
 */
export const recordGameAPI = (data) => {
    return http.post("/app/game/record", data);
};
