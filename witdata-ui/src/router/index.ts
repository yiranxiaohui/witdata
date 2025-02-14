import { createMemoryHistory, createRouter, RouteRecordRaw } from "vue-router";
import IndexView from "@/views/index.vue"

const routes = [
    {
        path: '',
        component: IndexView,
        redirect: "/home",
        children: [
            {
                path: '/home',
                component: () => import('@/views/home/index.vue'),
            },
            {
                path: '/teacher',
                component: () => import('@/views/teacher/index.vue'),
            },
            {
                path: '/community',
                component: () => import('@/views/community/index.vue'),
            },
            {
                path: '/message',
                component: () => import('@/views/message/index.vue'),
            },
            {
                path: '/my',
                component: () => import('@/views/my/index.vue'),
            },
        ]
    },
    {
        path: '/login',
        component: () => import('@/views/my/login/index.vue'),
        beforeRouteLeave: (_to: any, _from: any, next: any) => {
            next("/home");
        }
    },
    {
        path: '/register',
        component: () => import('@/views/my/register/index.vue'),
        beforeRouteLeave: (_to: any, _from: any, next: any) => {
            next("/home");
        }
    },
    {
        path: '/message/search',
        component: () => import('@/views/message/search/index.vue')
    },
    {
        path: '/user/index/:id',
        component: () => import('@/views/my/index/index.vue'),
        props: true
    },
    {
        name: 'MessageChat',
        path: '/message/chat',
        component: () => import('@/views/message/chat/index.vue'),
        props: true
    },
    {
        name: 'OnlineCode',
        path: '/online/code',
        component: () => import('@/views/home/code/index.vue')
    },
    {
        name: 'OnlineCodeCreate',
        path: '/online/code/create',
        component: () => import('@/views/home/code/create/index.vue')
    },
    {
        name: 'UserCodeList',
        path: '/user/code/list',
        component: () => import('@/views/home/code/list/index.vue')
    },
    {
        name: 'UserInfo',
        path: '/user/info/:id',
        component: () => import('@/views/my/info/index.vue'),
        props: true,
    },
    {
        name: 'Nickname',
        path: '/user/info/nickname',
        component: () => import('@/views/my/info/nickname/index.vue'),
        props: true,
    },
    {
        name: 'Setting',
        path: '/setting',
        component: () => import('@/views/my/setting/index.vue'),
        props: true,
    },
    {
        name: 'CreateCommunity',
        path: '/community/create',
        component: () => import('@/views/community/create/index.vue'),
    }
] as Readonly<RouteRecordRaw[]>;

export const router = createRouter({
    history: createMemoryHistory(),
    routes: routes,
});

// // 路由守卫
// router.beforeEach((to, from, next) => {
//     if (to.path === '/login' || to.path === '/register') {
//         // 登录或注册页面，直接放行
//         next();
//     } else {
//         // 其他页面，检查用户是否已登录
//         const authStore = useAuthStore();
//         console.log(authStore.getIsLogin);
//         // if (!useAuthStore().getIsLogin) {
//         //     // 用户未登录，重定向到登录页面
//         //     next('/login');
//         // } else {
//         //     // 用户已登录，继续路由导航
//         //     next();
//         // }
//     }
// });