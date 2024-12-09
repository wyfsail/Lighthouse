import {createRouter, createWebHashHistory} from "vue-router";
import FileView from "@/views/files/index.vue"
import LoginView from "@/views/login/index.vue"

/**
 * @description 导出路由配置
 */
export const router = createRouter({
    history: createWebHashHistory(),
    routes: [
        {
            path: "/login",
            name: "login",
            component: LoginView
        },
        {
            path: "/",
            name: "file",
            component: FileView
        }
    ]
})
/**
 * @description 全局路由守卫
 */
router.beforeEach((to, from, next) => {
    next()
})