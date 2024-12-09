import {createRouter, createWebHashHistory} from "vue-router";
import Layout from "@/layout/Layout.vue";

/**
 * @description 导出路由配置
 * @type {Router}
 */
export const router = createRouter({
    history: createWebHashHistory(),
    routes: [
        /**
         * @description pc端路由
         */
        {
            path: "/",
            name: "index",
            component: Layout,
            meta: {
                name: "",
                auth: false
            },
            children: [
                {
                    path: "/",
                    name: "home",
                    component: () => import("@/views/index/index.vue"),
                },
                {
                    path: "/user",
                    name: "user",
                    component: () => import("@/views/user/user.vue"),
                }
            ],
        }
    ]
})
/**
 * @description 全局路由守卫
 */
router.beforeEach((to, from, next) => {
    next()
})