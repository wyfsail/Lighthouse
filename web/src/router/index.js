import {createRouter, createWebHistory} from "vue-router";
import {computerRoutes} from "@/router/computer.js";
import {mobileRoutes} from "@/router/mobile.js";
import {visualizationRoutes} from "@/router/visualization.js";
import ComputerAppView from "@/pages/computer/App.vue";
import MobileAppView from "@/pages/mobile/App.vue"
import VisualizationAppView from "@/pages/visualization/App.vue"


/**
 * @description 导出路由配置
 * @type {Router}
 */
export const router = createRouter({
    history: createWebHistory(),
    routes: [
    /**
     * @description 兼容路径（直接访问 /warning /profile）
     */
    {
        path: "/warning",
        redirect: "/page/warning"
    },
    {
        path: "/profile",
        redirect: "/page/profile"
    },
    /**
     * @description pc端路由
     */
    {
            path: "/",
            name: "computer",
            component: ComputerAppView,
            children: computerRoutes,
            meta: {
                auth: false,
                role: ["user","admin"],
            }
        },
        /**
         * @description 移动端路由
         */
        {
            path: "/m",
            name: "mobile",
            component: MobileAppView,
            children: mobileRoutes,
            meta:{
                auth: false,
                role: ["user","admin"],
            }
        },
        /**
         * @description 可视化路由
         */
        {
            path: "/visualization",
            name: "visualization",
            component: VisualizationAppView,
            children: visualizationRoutes,
            meta:{
                auth: false,
                role: ["user","admin"],
            }
        },
    ]
})
/**
 * @description 全局路由守卫
 */
router.beforeEach((to, from, next) => {
    next()
})