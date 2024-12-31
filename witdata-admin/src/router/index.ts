import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
	history: createWebHistory(import.meta.env.BASE_URL),
	routes: [
		{
			path: '/',
			name: 'home',
			component: () => import("@/views/home/index.vue"),
			children: [
				{
					path: '/user',
					name: 'user',
					component: () => import('@/views/user/index.vue')
				},
				{
					path: '/perm',
					name: 'perm',
					component: () => import('@/views/perm/index.vue')
				},
				{
					path: '/role',
					name: 'role',
					component: () => import('@/views/role/index.vue')
				},
				{
					path: '/docker',
					name: 'docker',
					component: () => import('@/views/docker/index.vue')
				}
			]
		},
		{
			path: '/login',
			name: 'login',
			component: () => import('@/views/login/index.vue'),
		},

	],
})

export default router
