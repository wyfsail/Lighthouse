import MainView from "@/pages/computer/main/Main.vue";

/**
 * @description 导出pc端路由
 * @type {[{path: string, name: string}]}
 */
const computerRoutes=[
    {
        path:"/",
        name:"index-pc",
        component:MainView,
        children:[
            {
                path:"/",
                name:"home",
                component:()=>import("@/pages/computer/home/Home.vue"),
            }
        ]
    },
    {
        path:"login",
        name:"login-pc",
        component:()=>import("@/pages/computer/login/Login.vue")
    },
    {
        path:"logout",
        name:"logout-pc",
        component:()=>import("@/pages/computer/logout/Logout.vue")
    },
]

export {computerRoutes}