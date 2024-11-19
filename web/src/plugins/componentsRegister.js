/**
 * @description 移动端组件注册
 */
import {
    BackTop,
    Badge,
    Button,
    Collapse,
    CollapseItem,
    Field,
    Image as VanImage,
    Picker,
    Popover,
    Popup,
    PullRefresh,
    Search,
    Swipe,
    SwipeCell,
    SwipeItem,
    Switch,
    TextEllipsis
} from "vant";
/**
 * @Description 导入数据埋点依赖
 */
import WebTracing from '@web-tracing/vue3'

export const install = (app) => {
    app.use(Button)
    app.use(Picker)
    app.use(Field)
    app.use(Popup)
    app.use(Badge)
    app.use(TextEllipsis)
    app.use(Popover)
    app.use(PullRefresh)
    app.use(Swipe)
    app.use(SwipeItem)
    app.use(Switch)
    app.use(BackTop)
    app.use(VanImage)
    app.use(SwipeCell)
    app.use(Search)
    app.use(Collapse);
    app.use(CollapseItem);


    // app.use(WebTracing, {
    //     dsn: '/api/webTrack/put',
    //     appName: 'TECGUI',
    //     debug: true,
    //     pv: true,
    //     performance: true,
    //     error: true,
    //     event: true,
    //     cacheMaxLength: 10,
    //     cacheWatingTime: 1000,
    //     /**
    //      * @Description 忽略请求路径
    //      */
    //     ignoreRequest: [
    //     ],
    //     afterSendData(data) {
    //     }
    // })
}
