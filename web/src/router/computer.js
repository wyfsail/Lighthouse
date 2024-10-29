import MainView from "@/pages/computer/index/Index.vue";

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
            },
            {
                path:"/home",
                name:"",
                component:()=>import("@/pages/computer/home/Home.vue"),
            },
            {
                path: "/announcement",
                name:"announcement",
                component:()=>import("@/pages/computer/index/sider/Announcement/announcement.vue")
            },
            {
                path:"/manage",
                name:"manage",
                component:()=>import("@/pages/computer/index/sider/Users/users.vue")
            },
            {
                path:"/operation",
                name:"operation",
                component:()=>import("@/pages/computer/index/sider/Operation_logs/operation.vue")
            },
            {
                path:"/logs",
                name:"logs",
                component:()=>import("@/pages/computer/index/sider/Login_logs/logs.vue")
            },
            {
                path:"/monitoring",
                name:"monitoring",
                component:()=>import("@/pages/computer/index/sider/Data_monitoring/monitoring.vue")
            },
            {
                path:"/online",
                name:"online",
                component:()=>import("@/pages/computer/index/sider/Online_users/online.vue")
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