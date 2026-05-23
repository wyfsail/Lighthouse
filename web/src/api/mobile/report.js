import { http } from "@/utils/http";

export const getWeeklyReportAPI = () => {
    return http.get("/app/report/weekly");
};
