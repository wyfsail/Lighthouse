import MainView from "@/pages/computer/prime/Index.vue";
import path from "path";

/**
 * @description 导出pc端路由
 * @type {[{path: string, name: string}]}
 */
const computerRoutes=[
    {
        path:"/",
        name:"index-pc",
        component:()=>import("@/pages/computer/index/Index.vue"),
        meta:{
            auth:false,
            role:"index"
        }
    },
    {
        path:"/page",
        name:"prime-pc",
        component:MainView,
        children:[
            {
                path:"",
                name:"home-pc-index",
                component:()=>import("@/pages/computer/home/Home.vue"),
                meta:{
                    auth:true,
                    role:"index"
                }
            },
            {
                path: "/announcement",
                name:"announcement-pc",
                component:()=>import("@/pages/computer/prime/announcement/Announcement.vue"),
                meta: {
                    auth: true,
                    role: "sys:notice"
                }
            },
            {
                path:"/page/user",
                name:"user-pc",
                component:()=>import("@/pages/computer/prime/user/User.vue"),
                meta:{
                    auth:true,
                    role:"sys:user:manager"
                }
            },
            {
                path:"/page/pages",
                name:"pages-pc",
                component:()=>import("@/pages/computer/prime/pages/Pages.vue"),
                meta:{
                    auth:true,
                    role:"sys:page:manager"
                }
            },
            {
                path: "/page/comments",
                name: "comments-pc",
                component:()=>import("@/pages/computer/prime/comments/Comments.vue"),
                meta:{
                    auth:true,
                    role:"sys:common:manager"
                }
            },
            {
                path: "/page/carte",
                name:"carte-pc",
                component:()=>import("@/pages/computer/prime/menu/Menu.vue"),
                meta:{
                    auth:true,
                    role:"sys:list:manager"
                }
            },
            {
                path: "/page/log",
                name: "log-pc",
                children:[
                    {
                        path:"/page/operation",
                        name:"operation-pc",
                        component:()=>import("@/pages/computer/prime/log/operation/Operation.vue"),
                        meta:{
                            auth:true,
                            role:"sys:log:opt"
                        }
                    },
                    {
                        path:"/page/logs",
                        name:"logs-pc",
                        component:()=>import("@/pages/computer/prime/log/logs/Logs.vue"),
                        meta:{
                            auth:true,
                            role:"sys:log:login"
                        }
                    }
                ]
            },
            {
                path: "/page/permission",
                name:"permission-pc",
                component:()=>import("@/pages/computer/prime/permission/Permission.vue"),
                meta:{
                    auth:true,
                    role:"sys:role:permission"
                }
            },
            {
                path: "/page/role",
                name:"role-pc",
                component:()=>import("@/pages/computer/prime/role/Role.vue"),
                meta:{
                    auth:true,
                    role:"sys:role:manager"
                }
            },
            {
                path: "/page/topic",
                name:"topic-pc",
                component:()=>import("@/pages/computer/prime/topic/Topic.vue"),
                meta:{
                    auth:true,
                    role:"sys:topic:manager"
                }
            },
            {
                path: "/page/type",
                name:"type-pc",
                component:()=>import("@/pages/computer/prime/type/Type.vue"),
                meta:{
                    auth:true,
                    role:"sys:type:manager"
                }
            },
            {
                path: "/page/question",
                name:"question-pc",
                component:()=>import("@/pages/computer/prime/question/Question.vue"),
                meta:{
                    auth:true,
                    role:"sys:question"
                }
            },
            {
                path: "/page/report",
                name:"report-pc",
                component:()=>import("@/pages/computer/prime/report/Report.vue"),
                meta:{
                    auth:true,
                    role:"sys:test:self"
                }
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