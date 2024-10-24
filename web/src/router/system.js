import Home from "@/pages/system/Home/Home.vue";
/**
 * @description 导出可视化路由
 * @type {[{path: string, name: string}]}
 */
const systemRoutes=[
    {
        path:"",
        name:"",
        component:Home,
        children:[
            {
                path: "",
                name: "",
                component:() => import("@/pages/system/Home/sider/Main/main.vue"),
            },
            {
                path:"/users_m",
                name:"users_m",
                component:()=>import("@/pages/system/Home/sider/Users/users_m.vue")
            },
            {
                path: "/announcement",
                name:"announcement",
                component:()=>import("@/pages/system/Home/sider/Announcement/announcement.vue")
            },
            {
                path:"/operation_logs",
                name:"operation_logs",
                component:()=>import("@/pages/system/Home/sider/Operation_logs/operation_logs.vue")
            },
            {
                path:"/login_logs",
                name:"login_logs",
                component:()=>import("@/pages/system/Home/sider/Login_logs/login_logs.vue")
            },
            {
                path:"/data_monitoring",
                name:"data_monitoring",
                component:()=>import("@/pages/system/Home/sider/Data_monitoring/data_monitoring.vue")
            },
            {
                path:"/online_users",
                name:"online_users",
                component:()=>import("@/pages/system/Home/sider/Online_users/online_users.vue")
            }
        ]
    }
]

export {systemRoutes}