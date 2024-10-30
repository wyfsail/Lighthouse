import MainView from "@/pages/computer/prime/Index.vue";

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
        path:"/prime",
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
                path:"/postings",
                name:"postings-pc",
                component:()=>import("@/pages/computer/prime/postings/Postings.vue")
            },
            {
                path: "/comments",
                name: "comments-pc",
                component:()=>import("@/pages/computer/prime/comments/Comments.vue")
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