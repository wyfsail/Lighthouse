import Home from "@/pages/mobile/home/Home.vue";

/**
 * @description 导出移动端路由
 * @type {[{path: string, name: string}]}
 */
const mobileRoutes=[
    {
        path:"",
        name:"m-home",
        component:Home,
        meta:{
            auth:false,
            role:""
        }
    },
    {
        path:"login",
        name:"m-login",
        component:()=>import("@/pages/mobile/login/Login.vue"),
    },
    {
        path:"sign",
        name:"m-sign",
        component:()=>import("@/pages/mobile/login/Sign.vue"),
    },
    {
        path:"reset",
        name:"m-reset",
        component:()=>import("@/pages/mobile/login/Reset.vue"),
    },
    {
        path:"page",
        name:"m-page",
        component:()=>import("@/pages/mobile/page/Page.vue"),
        children:[
            {
                path:"",
                name:"m-page-index",
                component:()=>import("@/pages/mobile/page/Index/Index.vue")
            },
            {
                path:"message",
                name:"m-page-message",
                component:()=>import("@/pages/mobile/page/message/Message.vue")
            },
            {
                path:"insert",
                name:"m-page-robot",
                component:()=>import("@/pages/mobile/page/robot/Robot.vue")
            },
            {
                path:"me",
                name:"m-page-me",
                component:()=>import("@/pages/mobile/page/message/Message.vue")
            },
        ]
    },
]

export {mobileRoutes}