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
    Radio,
    RadioGroup,
    Popover,
    Popup,
    PullRefresh,
    Search,
    Swipe,
    SwipeCell,
    SwipeItem,
    Switch,
    TextEllipsis,
    Progress,
    Checkbox,
    CheckboxGroup,
    Form,
    Loading,
    Icon,
    Grid,
    GridItem,
    ActionSheet,
    Tab,
    Tabs,
    FloatingBubble,
    CellGroup,
    Tag,
    List,
    Calendar,
    NavBar,
    Uploader,
    Dialog,
    NoticeBar
} from "vant";
import {
    Skeleton,
    SkeletonTitle,
    SkeletonImage,
    SkeletonAvatar,
    SkeletonParagraph,
} from 'vant';
/**
 * @Description 导入数据埋点依赖
 */
import WebTracing from '@web-tracing/vue3'
import {router} from "@/router/index.js";
import plugins from "@/plugins/index.js";
import ArcoVue, {Message} from "@arco-design/web-vue";
import ArcoVueIcon from "@arco-design/web-vue/es/icon/index.js";
import {createPinia} from "pinia";
import {eventUpload} from "@/api/public.js";

const pinia = createPinia()

export const install = (app) => {
    app.use(router)
    app.use(plugins)
    app.use(pinia)
    app.use(ArcoVue);
    app.use(ArcoVueIcon);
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
    app.use(Skeleton);
    app.use(SkeletonTitle);
    app.use(SkeletonImage);
    app.use(SkeletonAvatar);
    app.use(SkeletonParagraph);
    app.use(Progress)
    app.use(Radio)
    app.use(RadioGroup)
    app.use(Checkbox)
    app.use(CheckboxGroup)
    app.use(Form)
    app.use(Loading)
    app.use(Icon)
    app.use(Grid)
    app.use(GridItem)
    app.use(ActionSheet)
    app.use(Tab)
    app.use(Tabs)
    app.use(FloatingBubble)
    app.use(CellGroup)
    app.use(Tag)
    app.use(List)
    app.use(Calendar)
    app.use(NavBar)
    app.use(Uploader)
    app.use(Dialog)
    app.use(NoticeBar)
    Message._context = app._context;


    app.use(WebTracing, {
        dsn: '/api/sys/webTrack/put',
        appName: 'TECGUI',
        debug: false,
        pv: true,
        performance: true,
        error: true,
        event: true,
        cacheMaxLength: 10,
        cacheWatingTime: 1000,
        /**
         * @Description 忽略请求路径
         */
        ignoreRequest: [],
        beforeSendData(data) {
            try{
                eventUpload(data).then(_res =>{})
            }catch (e){
                console.log(e)
            }

            return false
        },
        afterSendData(data) {
        }
    })
}
