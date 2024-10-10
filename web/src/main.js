/**
 * @description 注册svg icon图标
 */
import "virtual:svg-icons-register";
import { createApp } from "vue";
/**
 * @description 导入基础样式文件
 */
import '@arco-design/web-vue/dist/arco.css';
import "./assets/styles/base.scss";
/**
 * @description 导入路由配置
 */
import {router} from "@/router/index.js";
import App from "./App.vue";


const app=createApp(App)
app.use(router)
app.mount("#app");
