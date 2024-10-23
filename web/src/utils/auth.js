// 单点登录地址
const loginUrl =  '/login?back=' + encodeURIComponent(location.href);
// 单点注销地址
const logoutUrl ='/api/sso/logout?cn-tecgui=' + localStorage.getItem("cn-tecgui") + '&back=' + location.href+"login";
/**
 * 登录
 */
export const handleLogin=()=>{
    window.location.href = loginUrl;
}
/**
 * 注销登录
 */
export const handleLogout = () => {
    window.location.href = logoutUrl;
}