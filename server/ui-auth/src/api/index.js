import {http} from "@/utils/http.js";

export const projectListApi = () => {
    return http.get("/auth/servers")
}