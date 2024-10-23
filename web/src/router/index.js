import {createRouter, createWebHistory} from "vue-router";
import {computerRoutes} from "@/router/computer.js";
import {mobileRoutes} from "@/router/mobile.js";
import {visualizationRoutes} from "@/router/visualization.js";
import ComputerAppView from "@/pages/computer/App.vue";
import MobileAppView from "@/pages/mobile/App.vue"
import VisualizationAppView from "@/pages/visualization/App.vue"
import {systemRoutes} from "@/router/system.js";
import systemAppView from "@/pages/system/App.vue"

/**
 * @description 导出路由配置
 * @type {Router}
 */
export const router = createRouter({
    history: createWebHistory(),
    routes: [
        /**
         * @description pc端路由
         */
        {
            path: "/",
            name: "computer",
            component: ComputerAppView,
            children: computerRoutes,
            meta:{
                name:"",
                auth:false
            }
        },
        /**
         * @description 移动端路由
         */
        {
            path: "/m",
            name: "mobile",
            component: MobileAppView,
            children: mobileRoutes
        },
        /**
         * @description 可视化路由
         */
        {
            path: "/visualization",
            name: "visualization",
            component: VisualizationAppView,
            children: visualizationRoutes
        },
        /**
         * @description 后台管理系统路由
         */
        {
            path:"/system",
            name: "system",
            component:systemAppView,
            children: systemRoutes
        }
    ]
})
/**
 * @description 全局路由守卫
 */
router.beforeEach((to, from, next) => {
    next()
})