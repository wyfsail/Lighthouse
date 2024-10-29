import MainView from "@/pages/computer/main/Index.vue";

/**
 * @description 导出pc端路由
 * @type {[{path: string, name: string}]}
 */
const computerRoutes=[
    {
        path:"/",
        name:"index-pc",
        component:()=>import("@/pages/computer/index/Index.vue")
    },
    {
        path:"/main",
        name:"index-pc",
        component:MainView,
        children:[
            {
                path:"/",
                name:"home-pc",
                component:()=>import("@/pages/computer/home/Home.vue"),
            },
            {
                path: "/home",
                name: "home",
                component:()=>import("@/pages/computer/home/Home.vue")
            },
            {
                path:"/user",
                name:"user-pc",
                component:()=>import("@/pages/computer/main/user/User.vue")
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