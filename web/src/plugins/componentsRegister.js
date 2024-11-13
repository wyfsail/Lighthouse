/**
 * @description 移动端组件注册
 */
import {Button} from "vant";
import {Picker} from 'vant';
import {Field} from "vant";
import { Search } from 'vant';
import { Collapse, CollapseItem } from 'vant';
import {Popup,
    Badge,
    TextEllipsis,
    Popover,
    PullRefresh,
    Swipe,
    SwipeItem,
    Switch,
    BackTop,
    Image as VanImage,
    SwipeCell} from "vant";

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
}