import Home from "@/pages/mobile/home/Home.vue";

/**
 * @description 导出移动端路由
 * @type {[{path: string, name: string}]}
 */
const mobileRoutes = [
    {
        path: "",
        name: "m-home",
        component: Home,
        meta: {
            auth: false,
            role: ""
        }
    },
    {
        path: "login",
        name: "m-login",
        component: () => import("@/pages/mobile/login/Login.vue"),
    },
    {
        path: "page",
        name: "m-page",
        component: () => import("@/pages/mobile/page/Page.vue"),
        children: [
            {
                path: "",
                name: "m-page-index",
                component: () => import("@/pages/mobile/page/Index/Index.vue")
            },
            {
                path: "message",
                name: "m-page-message",
                component: () => import("@/pages/mobile/page/message/Message.vue")
            },
            {
                path: "app",
                name: "m-page-app",
                component: () => import("@/pages/mobile/page/application/Application.vue")
            },
            {
                path: "me",
                name: "m-page-me",
                component: () => import("@/pages/mobile/page/me/Me.vue")
            },
            {
                path: "vr",
                name: "m-page-vr",
                component: () => import("@/pages/mobile/page/vr/Index.vue"),
                meta: {
                    title: "虚拟数字人"
                }
            },
            {
                path: "question",
                name: "m-page-question",
                component: () => import("@/pages/mobile/page/question/Index.vue"),
                meta: {
                    title: "问题答疑"
                }
            },
            {
                path: "survey",
                name: "m-page-survey",
                component: () => import("@/pages/mobile/page/survey/index.vue"),
                meta: {
                    title: "自测问卷"
                }
            },
            {
                path: "chat",
                name: "m-page-chat",
                component: () => import("@/pages/mobile/page/chat/Chat.vue"),
                meta: {
                    title: "虚拟陪伴"
                }
            },
            {
                path: "editor",
                name: "m-page-editor",
                meta: {
                    title: "编辑"
                },
                component: () => import("@/pages/mobile/page/editor/Editor.vue")
            },
            {
                path: "detail",
                name: "m-page-detail",
                meta: {
                    title: "详情"
                },
                component: () => import("@/pages/mobile/page/detail/Detail.vue")
            },
            {
                path: "setting",
                name: "m-page-setting",
                meta: {
                    title: "设置"
                },
                component: () => import("@/pages/mobile/page/setting/Setting.vue")
            },
            {
                path: "my",
                name: "m-page-my",
                meta: {
                    title: "我的文章"
                },
                component: () => import("@/pages/mobile/page/list/MyPage.vue")
            },
        ]
    },
]

export {mobileRoutes}