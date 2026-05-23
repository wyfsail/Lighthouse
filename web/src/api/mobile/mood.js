import { http } from "@/utils/http";

export const addMoodAPI = (data) => {
    return http.post("/app/mood/add", data);
};

