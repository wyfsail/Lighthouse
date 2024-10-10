import {createRouter, createWebHistory} from "vue-router";
import {computerRoutes} from "@/router/computer.js";
import {mobileRoutes} from "@/router/mobile.js";
import ComputerAppView from "@/pages/computer/App.vue";
import MobileAppView from "@/pages/mobile/App.vue"

/**
 * @description 导出路由配置
 * @type {Router}
 */
export const router = createRouter({
    history: createWebHistory(),
    routes: [
        {
            path: "/",
            name: "computer",
            component: ComputerAppView,
            children: computerRoutes
        },
        {
            path: "/m",
            name: "mobile",
            component: MobileAppView,
            children: mobileRoutes
        }
    ]
})