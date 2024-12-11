import { createApp } from 'vue';
import TDesign from 'tdesign-vue-next';
import App from './app.vue';
import "./static/index.less"

import VueCookies from 'vue3-cookies'


// 引入组件库的少量全局样式变量
import 'tdesign-vue-next/es/style/index.css';

const app = createApp(App);
app.use(VueCookies)
app.config.globalProperties.$cookies = VueCookies
app.use(TDesign);
app.mount('#app');
