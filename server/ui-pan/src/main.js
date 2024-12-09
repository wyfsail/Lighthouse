/**
 * @description 注册svg icon图标
 */
import "virtual:svg-icons-register";
import {createApp} from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import App from './App.vue'
import "./assets/styles/style.css"
import {createPinia} from "pinia";
import '../monaco-config';
import {router} from "@/router/index";
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

const pinia = createPinia()

const app = createApp(App)

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
app.use(router)
app.use(pinia)
app.use(ElementPlus)
app.mount('#app')
