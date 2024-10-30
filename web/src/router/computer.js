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
        name:"main-pc",
        component:MainView,
        children:[
            {
                path:"/main",
                name:"home-pc",
                component:()=>import("@/pages/computer/home/Home.vue"),
            },
            {
                path: "/home",
                name: "home",
                component:()=>import("@/pages/computer/home/Home.vue")
            },
            {
                path: "/announcement",
                name:"announcement-pc",
                component:()=>import("@/pages/computer/main/announcement/Announcement.vue")
            },
            {
                path:"/user",
                name:"user-pc",
                component:()=>import("@/pages/computer/main/user/User.vue")
            },
            {
                path:"/postings",
                name:"postings-pc",
                component:()=>import("@/pages/computer/main/postings/Postings.vue")
            },
            {
                path: "/comments",
                name: "comments-pc",
                component:()=>import("@/pages/computer/main/comments/Comments.vue")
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