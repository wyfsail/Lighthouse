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
                path:"app",
                name:"m-page-app",
                component:()=>import("@/pages/mobile/page/application/Application.vue")
            },
            {
                path:"me",
                name:"m-page-me",
                component:()=>import("@/pages/mobile/page/me/Me.vue")
            },
        ]
    },
    {
        path:"editor",
        name:"m-page-editor",
        component:()=>import("@/pages/mobile/page/editor/Editor.vue")
    },
    {
        path:"detail",
        name:"m-page-detail",
        component:()=>import("@/pages/mobile/page/detail/Detail.vue")
    },
    {
        path:"setting",
        name:"m-page-setting",
        component:()=>import("@/pages/mobile/page/setting/Setting.vue")
    },
    {
        path:"mypage",
        name:"m-page-mypapge",
        component:()=>import("@/pages/mobile/page/list/MyPage.vue")
    },
]

export {mobileRoutes}