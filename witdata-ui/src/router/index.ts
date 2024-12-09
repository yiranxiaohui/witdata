import { createMemoryHistory, createRouter } from "vue-router";
import IndexView from "@/views/index.vue"
import { Child } from "@tauri-apps/plugin-shell";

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
        component: () => import('@/views/my/login/index.vue')
    },
    {
        path: '/register',
        component: () => import('@/views/my/register/index.vue')
    },
    {
        path: '/message/search',
        component: () => import('@/views/message/search/index.vue')
    },
    {
        path: '/user/index/:id',
        component: () => import('@/views/my/index/index.vue'),
        props: true
    }
]

export const router = createRouter({
    history: createMemoryHistory(),
    routes,
})