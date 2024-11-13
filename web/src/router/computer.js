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
        component:()=>import("@/pages/computer/index/Index.vue")
    },
    {
        path:"/",
        name:"prime-pc",
        component:MainView,
        children:[
            {
                path:"/prime",
                name:"home-pc",
                component:()=>import("@/pages/computer/home/Home.vue"),
            },
            {
                path: "/announcement",
                name:"announcement-pc",
                component:()=>import("@/pages/computer/prime/announcement/Announcement.vue")
            },
            {
                path:"/user",
                name:"user-pc",
                component:()=>import("@/pages/computer/prime/user/User.vue")
            },
            {
                path:"/pages",
                name:"pages-pc",
                component:()=>import("@/pages/computer/prime/pages/Pages.vue")
            },
            {
                path: "/comments",
                name: "comments-pc",
                component:()=>import("@/pages/computer/prime/comments/Comments.vue")
            },
            {
                path: "/carte",
                name:"carte-pc",
                component:()=>import("@/pages/computer/prime/menu/Menu.vue")
            },
            {
                path: "/log",
                name: "log-pc",
                children:[
                    {
                        path:"/operation",
                        name:"operation-pc",
                        component:()=>import("@/pages/computer/prime/log/operation/Operation.vue")
                    },
                    {
                        path:"/logs",
                        name:"logs-pc",
                        component:()=>import("@/pages/computer/prime/log/logs/Logs.vue")
                    }
                ]
            },
            {
                path: "/permission",
                name:"permission-pc",
                component:()=>import("@/pages/computer/prime/permission/Permission.vue")
            },
            {
                path: "/role",
                name:"role-pc",
                component:()=>import("@/pages/computer/prime/role/Role.vue")
            },
            {
                path: "/topic",
                name:"topic-pc",
                component:()=>import("@/pages/computer/prime/topic/Topic.vue")
            },
            {
                path: "/type",
                name:"type-pc",
                component:()=>import("@/pages/computer/prime/type/Type.vue")
            },
            {
                path: "/question",
                name:"question-pc",
                component:()=>import("@/pages/computer/prime/question/Question.vue")
            },
            {
                path: "/report",
                name:"report-pc",
                component:()=>import("@/pages/computer/prime/report/Report.vue")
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