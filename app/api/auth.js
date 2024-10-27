import { http, toast} from 'uview-plus'

export const loginApi=(data,config={})=>{
	return http.post('http://sso.tecgui.cn/sso/doLogin', data )
}
export const isLoginApi=()=>{
	return http.post('/sso/isLogin')
}

export const getLoginInfoApi=()=>{
	return http.get('/im/getLoginInfo')
}

export const logoutApi=()=>{
	return http.get('http://sso.tecgui.cn/sso/logout')
}

