import MainView from "@/pages/computer/page/Index.vue";

/**
 * @description 导出pc端路由
 * @type {[{path: string, name: string}]}
 */
const computerRoutes = [
    {
        path: "/",
        name: "index-pc",
        component: () => import("@/pages/computer/index/Index.vue"),
        meta: {
            auth: false,
            role: "index"
        }
    },
    {
        path: "/page",
        name: "page-pc",
        component: MainView,
        meta:{
            auth: true,
            role: ["user","admin"],
        },
        children: [
            {
                path: "",
                name: "home-pc-index",
                component: () => import("@/pages/computer/page/home/Home.vue"),
                meta: {
                    auth: true,
                    role: "index"
                }
            },
            {
                path: "announcement",
                name: "announcement-pc",
                component: () => import("@/pages/computer/page/notice/Notice.vue"),
                meta: {
                    auth: true,
                    role: "sys:notice"
                }
            },
            {
                path: "user",
                name: "user-pc",
                component: () => import("@/pages/computer/page/user/User.vue"),
                meta: {
                    auth: true,
                    role: "sys:user:manager"
                }
            },
            {
                path: "pages",
                name: "pages-pc",
                component: () => import("@/pages/computer/page/pages/Pages.vue"),
                meta: {
                    auth: true,
                    role: "sys:page:manager"
                }
            },
            {
                path: "comments",
                name: "comments-pc",
                component: () => import("@/pages/computer/page/comments/Comments.vue"),
                meta: {
                    auth: true,
                    role: "sys:common:manager"
                }
            },
            {
                path: "carte",
                name: "carte-pc",
                component: () => import("@/pages/computer/page/menu/Menu.vue"),
                meta: {
                    auth: true,
                    role: "sys:list:manager"
                }
            },
            {
                path: "logs",
                name: "logs-pc",
                component: () => import("@/pages/computer/page/log/Log.vue"),
                meta: {
                    auth: true,
                    role: "sys:log:login"
                }
            },
            {
                path: "permission",
                name: "permission-pc",
                component: () => import("@/pages/computer/page/permission/Permission.vue"),
                meta: {
                    auth: true,
                    role: "sys:role:permission"
                }
            },
            {
                path: "role",
                name: "role-pc",
                component: () => import("@/pages/computer/page/role/Role.vue"),
                meta: {
                    auth: true,
                    role: "sys:role:manager"
                }
            },
            {
                path: "topic",
                name: "topic-pc",
                component: () => import("@/pages/computer/page/topic/Topic.vue"),
                meta: {
                    auth: true,
                    role: "sys:topic:manager"
                }
            },
            {
                path: "type",
                name: "type-pc",
                component: () => import("@/pages/computer/page/type/Type.vue"),
                meta: {
                    auth: true,
                    role: "sys:type:manager"
                }
            },
            {
                path: "question",
                name: "question-pc",
                component: () => import("@/pages/computer/page/question/Question.vue"),
                meta: {
                    auth: true,
                    role: "sys:question"
                }
            },
            {
                path: "report",
                name: "report-pc",
                component: () => import("@/pages/computer/page/report/Report.vue"),
                meta: {
                    auth: true,
                    role: "sys:test:self"
                }
            },
            {
                path: "method",
                name: "method-pc",
                component: () => import("@/pages/computer/page/method/Method.vue"),
                meta: {
                    auth: true,
                    role: "sys:method:manager"
                }
            },
            {
                path: "warning",
                name: "warning-pc",
                component: () => import("@/pages/computer/page/warning/Warning.vue"),
                meta: {
                    auth: true,
                    role: "sys:warning:manager"
                }
            },
            {
                path: "profile",
                name: "profile-pc",
                component: () => import("@/pages/computer/page/profile/Profile.vue"),
                meta: {
                    auth: true,
                    role: "sys:profile:manager"
                }
            }
        ]
    },
    {
        path: "login",
        name: "login-pc",
        component: () => import("@/pages/computer/login/Login.vue"),
        meta: {
            auth: false,
        }
    },
    {
        path: "logout",
        name: "logout-pc",
        component: () => import("@/pages/computer/logout/Logout.vue"),
        meta: {
            auth: false,
        }
    },
]

export {computerRoutes}