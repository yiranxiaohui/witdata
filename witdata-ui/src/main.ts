import { createApp } from "vue";
import App from "./App.vue";
import { router } from "./router"
import { Icon, Tabbar, TabbarItem, Image, Form, Field, CellGroup, Button, Uploader, Toast, Grid, GridItem, Dialog, Popover, Search, List, Cell, Cascader, Badge, Picker, Popup, Swipe, SwipeItem } from "vant";
import { createPinia } from "pinia";
import '@vant/touch-emulator';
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
app.use(Badge);
app.use(Picker);
app.use(Popup);
app.use(Swipe);
app.use(SwipeItem);

app.mount("#app");