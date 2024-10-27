import App from './App'
import uviewPlus from 'uview-plus'
import { http, toast} from 'uview-plus'
import {base_url} from "@/common/http.js"
http.setConfig((config) => {
    /* config 为默认全局配置*/
    config.baseURL = base_url; /* 根域名 */
	config.header={
		"Content-Type": "application/x-www-form-urlencoded; charset=UTF-8",
		"cn-tecgui":uni.getStorageSync("token"),
	}
    return config
})

// #ifndef VUE3
import Vue from 'vue'
import './uni.promisify.adaptor'
Vue.config.productionTip = false
App.mpType = 'app'

const app = new Vue({
  ...App
})
app.$mount()
// #endif

// #ifdef VUE3
import { createSSRApp } from 'vue'
export function createApp() {
  const app = createSSRApp(App)
  app.use(uviewPlus)
  return {
    app
  }
}
// #endif