import Home from "@/pages/visualization/home/Home.vue";
import Page from "@/pages/visualization/page/Page.vue"

/**
 * @description 导出可视化路由
 * @type {[{path: string, name: string}]}
 */
const visualizationRoutes = [
    {
        path: "",
        name: "visual-home",
        component: Home,
        meta:{
            auth: true,
            role: ["user","admin"],
        }
    },
    {
        path: "page",
        name: "visual-page",
        component: Page,
        meta:{
            auth: true,
            role: ["user","admin"],
        }
    },
]

export {visualizationRoutes}