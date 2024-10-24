import MainView from "@/pages/computer/index/Index.vue";

/**
 * @description 导出pc端路由
 * @type {[{path: string, name: string}]}
 */
const computerRoutes=[
    {
        path:"/main",
        name:"index-pc",
        component:MainView,
        children:[
            {
                path:"/",
                name:"home",
                component:()=>import("@/pages/computer/home/Home.vue"),
            },
            {
                path:"/main",
                name:"main",
                component:()=>import("@/pages/computer/index/sider/Main/main.vue"),
            },
            {
                path:"/users_m",
                name:"users_m",
                component:()=>import("@/pages/computer/index/sider/Users/users_m.vue")
            },
            {
                path: "/announcement",
                name:"announcement",
                component:()=>import("@/pages/computer/index/sider/Announcement/announcement.vue")
            },
            {
                path:"/operation_logs",
                name:"operation_logs",
                component:()=>import("@/pages/computer/index/sider/Operation_logs/operation_logs.vue")
            },
            {
                path:"/login_logs",
                name:"login_logs",
                component:()=>import("@/pages/computer/index/sider/Login_logs/login_logs.vue")
            },
            {
                path:"/data_monitoring",
                name:"data_monitoring",
                component:()=>import("@/pages/computer/index/sider/Data_monitoring/data_monitoring.vue")
            },
            {
                path:"/online_users",
                name:"online_users",
                component:()=>import("@/pages/computer/index/sider/Online_users/online_users.vue")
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