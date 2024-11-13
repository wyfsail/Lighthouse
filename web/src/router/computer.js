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
                path:"/user",
                name:"user-pc",
                component:()=>import("@/pages/computer/prime/user/User.vue"),
                meta:{
                    auth:true,
                    role:"sys:user:manager"
                }
            },
            {
                path:"/pages",
                name:"pages-pc",
                component:()=>import("@/pages/computer/prime/pages/Pages.vue"),
                meta:{
                    auth:true,
                    role:"sys:page:manager"
                }
            },
            {
                path: "/comments",
                name: "comments-pc",
                component:()=>import("@/pages/computer/prime/comments/Comments.vue"),
                meta:{
                    auth:true,
                    role:"sys:common:manager"
                }
            },
            {
                path: "/carte",
                name:"carte-pc",
                component:()=>import("@/pages/computer/prime/menu/Menu.vue"),
                meta:{
                    auth:true,
                    role:"sys:list:manager"
                }
            },
            {
                path: "/log",
                name: "log-pc",
                children:[
                    {
                        path:"/operation",
                        name:"operation-pc",
                        component:()=>import("@/pages/computer/prime/log/operation/Operation.vue"),
                        meta:{
                            auth:true,
                            role:"sys:log:opt"
                        }
                    },
                    {
                        path:"/logs",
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
                path: "/permission",
                name:"permission-pc",
                component:()=>import("@/pages/computer/prime/permission/Permission.vue"),
                meta:{
                    auth:true,
                    role:"sys:role:permission"
                }
            },
            {
                path: "/role",
                name:"role-pc",
                component:()=>import("@/pages/computer/prime/role/Role.vue"),
                meta:{
                    auth:true,
                    role:"sys:role:manager"
                }
            },
            {
                path: "/topic",
                name:"topic-pc",
                component:()=>import("@/pages/computer/prime/topic/Topic.vue"),
                meta:{
                    auth:true,
                    role:"sys:topic:manager"
                }
            },
            {
                path: "/type",
                name:"type-pc",
                component:()=>import("@/pages/computer/prime/type/Type.vue"),
                meta:{
                    auth:true,
                    role:"sys:type:manager"
                }
            },
            {
                path: "/question",
                name:"question-pc",
                component:()=>import("@/pages/computer/prime/question/Question.vue"),
                meta:{
                    auth:true,
                    role:"sys:question"
                }
            },
            {
                path: "/report",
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