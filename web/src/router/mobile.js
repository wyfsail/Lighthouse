import Home from "@/pages/mobile/home/Home.vue";

/**
 * @description 导出移动端路由
 * @type {[{path: string, name: string}]}
 */
const mobileRoutes=[
    {
        path:"",
        name:"m-home",
        component:Home,
    },
    {
        path:"login",
        name:"m-login",
        component:()=>import("@/pages/mobile/login/Login.vue"),
    },
]

export {mobileRoutes}