import { createApp } from "vue";
import App from "./App.vue";
import { router } from "./router"
import { Icon, Tabbar, TabbarItem, Image, Form, Field, CellGroup, Button, Uploader, Toast, Grid, GridItem, Dialog, Popover, Search, List, Cell, Cascader } from "vant";
import { createPinia } from "pinia";
import { useAuthStore } from '@/store/auth'

import "@xterm/xterm/css/xterm.css"
import 'vant/lib/index.css';

const pinia = createPinia();
const app = createApp(App);
app.use(router);
app.use(pinia);

app.use(Tabbar); app.use(Cascader);
app.use(TabbarItem);
app.use(Icon);
app.use(Image);
app.use(Field);
app.use(CellGroup);
app.use(Button);
app.use(Form);
app.use(Uploader);
app.use(Toast);
app.use(Grid);
app.use(GridItem);
app.use(Dialog);
app.use(Popover);
app.use(Search);
app.use(List);
app.use(Cell);

// 全局路由守卫
router.beforeEach((to: any, from: any, next: any) => {
    // 从pinia获取用户的登录状态
    const userInfo = useAuthStore();
    if (userInfo.getIsLogin) {
        if (to.path === '/login') {
            next({
                path: '/home'
            })
        } else {
            next()
        }
    } else {
        if (to.path === '/login') {
            next()
        } else {
            next({
                path: '/login'
            })
        }
    }
})

app.mount("#app");