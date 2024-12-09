import {http} from "@/utils/http.js";

export const eventUpload = (data) => {
    return http.post("/sys/webTrack/put", data)
}