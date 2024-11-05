/**
 * @description 注册svg icon图标
 */
import "virtual:svg-icons-register";
import { createApp } from "vue";
/**
 * @description 导入基础样式文件
 */
import '@arco-design/web-vue/dist/arco.css';
import 'vant/lib/index.css';
import "./assets/styles/base.scss";
import "./assets/styles/vant-theme.scss"
import App from "./App.vue";
import plugins from "@/plugins";
import {router} from "@/router/index.js";
import ArcoVue from '@arco-design/web-vue';
import {createPinia} from "pinia";
import {install} from "@/plugins/componentsRegister.js";
import ArcoVueIcon from "@arco-design/web-vue/es/icon";
import { Message } from '@arco-design/web-vue';


const pinia=createPinia()

const app=createApp(App)
install(app)
app.use(router)
app.use(plugins)
app.use(pinia)
app.use(ArcoVue);
app.use(ArcoVueIcon);
app.mount("#app");
Message._context = app._context;

