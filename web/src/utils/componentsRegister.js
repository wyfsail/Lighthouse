/**
 * @description 导入路由配置
 */
import {router} from "@/router/index.js";
/**
 * @description 导入vant组件
 */
import {Button} from "vant";
export const install=(app)=>{
    app.use(router)
    app.use(Button)
}