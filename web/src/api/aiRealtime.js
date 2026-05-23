import {http} from "@/utils/http.js";

const REALTIME_API_KEY = "e2cbedc8b24b449da7458b73fe0594c2.dhzaRhvdP3tQ6z4i";
const DEFAULT_SERVER_URL = "wss://open.bigmodel.cn/api/paas/v4/realtime";
const LOCAL_REALTIME_ENDPOINT = "http://localhost:9002/app/ai/realtime/url";

export const fetchRealtimeUrl = async () => {
  const attempt = async (url) => {
    try {
      const res = await http.get(url === "/api" ? "/app/ai/realtime/url" : url);
      if (res?.data?.url) {
        console.log("fetchRealtimeUrl backend", res);
        return res.data.url;
      }
    } catch (error) {
      console.error("fetchRealtimeUrl error", error);
    }
    return null;
  };

  let signedUrl = await attempt(LOCAL_REALTIME_ENDPOINT);
  if (!signedUrl) {
    signedUrl = await attempt("/app/ai/realtime/url");
  }

  if (signedUrl) {
    return { url: signedUrl };
  }

  console.warn("获取实时通话地址失败，使用备用鉴权");
  return {
    url: `${DEFAULT_SERVER_URL}?authorization=${encodeURIComponent(`Bearer ${REALTIME_API_KEY}`)}`,
  };
};

