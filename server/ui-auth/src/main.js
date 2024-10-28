import { createApp } from 'vue';
import TDesign from 'tdesign-vue-next';
import App from './app.vue';
import {router} from "./router/index.js";
import {createPinia} from "pinia";

// 引入组件库的少量全局样式变量
import 'tdesign-vue-next/es/style/index.css';
import "@/assets/style/base.css"
import modal from "@/plugins/modal.js";

const pinia=createPinia()
const app = createApp(App);
app.config.globalProperties.$modal = modal
app.use(TDesign);
app.use(pinia)
app.use(router)
app.mount('#app')
