import {http} from '@/utils/http.js'

export const submitSurveyAPI = (data) => {
    return http.post('/app/survey/submit', data)
}