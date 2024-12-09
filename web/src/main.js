/**
 * @description 注册svg icon图标
 */
import "virtual:svg-icons-register";
import {createApp} from "vue";
/**
 * @description 导入基础样式文件
 */
import '@arco-design/web-vue/dist/arco.css';
import 'vant/lib/index.css';
import "./assets/styles/base.scss";
import "./assets/styles/vant-theme.scss"
import App from "./App.vue";
import {install} from "@/plugins/componentsRegister.js";

const app = createApp(App)
install(app)

app.mount("#app");


