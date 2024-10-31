/**
 * @description 导入路由配置
 */
import {Button} from "vant";
import { Picker } from 'vant';
import {Field} from "vant";
import {Popup,Badge} from "vant";

export const install=(app)=>{
    app.use(Button)
    app.use(Picker)
    app.use(Field)
    app.use(Popup)
    app.use(Badge)
}