import {G2}  from "@antv/g2";
import Theme from "@/assets/json/g2-theme.json"

export const initTheme=() => {
    // 定义主题
    function CustomTheme() {
        const light = G2.Light();
        return { ...light, color: 'red' };
    }
    // 注册主题
    G2.register('theme.custom', CustomTheme);
};