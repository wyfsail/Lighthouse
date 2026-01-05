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
            role: ["user","admin"]
        }
    },
    {
        path: "login",
        name: "m-login",
        component: () => import("@/pages/mobile/login/Login.vue"),
        meta: {
            auth: false,
            role: ["user","admin"]
        }
    },
    {
        path: "page",
        name: "m-page",
        component: () => import("@/pages/mobile/page/Page.vue"),
        meta: {
            auth: true,
            role: ["user","admin"]
        },
        children: [
            {
                path: "",
                name: "m-page-index",
                component: () => import("@/pages/mobile/page/Index/Index.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"]
                },
            },
            {
                path: "message",
                name: "m-page-message",
                component: () => import("@/pages/mobile/page/message/Message.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"]
                },
            },
            {
                path: "app",
                name: "m-page-app",
                component: () => import("@/pages/mobile/page/application/Application.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"]
                },
            },
            {
                path: "me",
                name: "m-page-me",
                component: () => import("@/pages/mobile/page/me/Me.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"]
                },
            },
            {
                path: "vr",
                name: "m-page-vr",
                component: () => import("@/pages/mobile/page/vr/Index.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "虚拟数字人"
                }
            },
            {
                path: "question",
                name: "m-page-question",
                component: () => import("@/pages/mobile/page/question/Index.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "问题答疑"
                }
            },
            {
                path: "survey",
                name: "m-page-survey",
                component: () => import("@/pages/mobile/page/survey/index.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "自测问卷"
                }
            },
            {
                path: "chat",
                name: "m-page-chat",
                component: () => import("@/pages/mobile/page/chat/Chat.vue"),
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "虚拟陪伴"
                }
            },
            {
                path: "editor",
                name: "m-page-editor",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "编辑"
                },
                component: () => import("@/pages/mobile/page/editor/Editor.vue")
            },
            {
                path: "detail",
                name: "m-page-detail",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "详情"
                },
                component: () => import("@/pages/mobile/page/detail/Detail.vue")
            },
            {
                path: "setting",
                name: "m-page-setting",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "设置"
                },
                component: () => import("@/pages/mobile/page/setting/Setting.vue")
            },
            {
                path: "my",
                name: "m-page-my",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "我的文章"
                },
                component: () => import("@/pages/mobile/page/list/MyPage.vue")
            },
            {
                path: "scan",
                name: "m-page-scan",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "扫一扫"
                },
                component: () => import("@/pages/mobile/page/scan/Index.vue")
            },
            {
                path: "relax",
                name: "m-page-relax",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "减压空间"
                },
                component: () => import("@/pages/mobile/page/relax/Index.vue")
            },
            {
                path: "relax/treehole",
                name: "m-page-relax-treehole",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "树洞倾诉"
                },
                component: () => import("@/pages/mobile/page/relax/treehole/Index.vue")
            },
            {
                path: "relax/music",
                name: "m-page-relax-music",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "音乐广场"
                },
                component: () => import("@/pages/mobile/page/relax/music/Index.vue")
            },
            {
                path: "relax/meditation",
                name: "m-page-relax-meditation",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "呼吸冥想"
                },
                component: () => import("@/pages/mobile/page/relax/meditation/Index.vue")
            },
            {
                path: "relax-test",
                name: "m-page-relax-test",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "心理测试"
                },
                component: () => import("@/pages/mobile/page/relax/test/Index.vue")
            },
            {
                path: "relax/whitenoise",
                name: "m-page-relax-whitenoise",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "白噪音"
                },
                component: () => import("@/pages/mobile/page/relax/whitenoise/Index.vue")
            },
            {
                path: "relax/game",
                name: "m-page-relax-game",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "解压游戏"
                },
                component: () => import("@/pages/mobile/page/relax/game/Index.vue")
            },
            {
                path: "relax/game/whac-a-mole",
                name: "m-page-relax-game-whac-a-mole",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "打地鼠"
                },
                component: () => import("@/pages/mobile/page/relax/game/WhacAMole.vue")
            },
            {
                path: "relax/game/wood-fish",
                name: "m-page-relax-game-wood-fish",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "电子木鱼"
                },
                component: () => import("@/pages/mobile/page/relax/game/WoodFish.vue")
            },
            {
                path: "relax/chat",
                name: "m-page-relax-chat",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "AI陪伴助手"
                },
                component: () => import("@/pages/mobile/page/relax/chat/Index.vue")
            },
            {
                path: "relax/mood-calendar",
                name: "m-page-relax-mood-calendar",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "心情日历"
                },
                component: () => import("@/pages/mobile/page/relax/mood-calendar/Index.vue")
            },
            {
                path: "relax/tools",
                name: "m-page-relax-tools",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "解压小工具"
                },
                component: () => import("@/pages/mobile/page/relax/tools/Index.vue")
            },
            {
                path: "relax/achievements",
                name: "m-page-relax-achievements",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "成就系统"
                },
                component: () => import("@/pages/mobile/page/relax/achievements/Index.vue")
            },
            {
                path: "relax/tasks",
                name: "m-page-relax-tasks",
                meta: {
                    auth: true,
                    role: ["user","admin"],
                    title: "每日任务"
                },
                component: () => import("@/pages/mobile/page/relax/tasks/Index.vue")
            },
        ]
    },
]

export {mobileRoutes}