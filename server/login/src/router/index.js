import {createRouter, createWebHistory} from "vue-router";
import MainView from "@/views/login/Login.vue";

export const router = createRouter({
    history: createWebHistory(),
    scrollBehavior: () => ({ y: 0 }),
    routes: [
        /**
         * @description pc端路由
         */
        {
            path: "/",
            name: "computer",
            component: MainView,
        },
        {
            path: "/sign",
            name: "computer",
            component: MainView,
        },
    ]
})