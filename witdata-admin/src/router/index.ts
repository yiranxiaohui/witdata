import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
	history: createWebHistory(import.meta.env.BASE_URL),
	routes: [
		{
			path: '/',
			name: 'Home',
			component: () => import("@/views/home/index.vue"),
			children: [
				{
					path: '/user',
					name: 'User',
					component: () => import('@/views/user/index.vue')
				},
				{
					path: '/perm',
					name: 'Perm',
					component: () => import('@/views/perm/index.vue')
				},
				{
					path: '/role',
					name: 'Role',
					component: () => import('@/views/role/index.vue')
				},
				{
					path: '/docker',
					name: 'Docker',
					component: () => import('@/views/docker/index.vue')
				},
				{
					"path": '/docker/container',
					"name": 'DockerContainer',
					component: () => import('@/views/docker/container/index.vue')
				},
				{
					"path": '/docker/instance',
					"name": 'DockerInstance',
					component: () => import('@/views/docker/instance/index.vue')
				},
				{
					"path": '/docker/image',
					"name": 'DockerImage',
					component: () => import('@/views/docker/image/index.vue')
				},
				{
					"path": '/online/code',
					"name": 'OnlineCode',
					component: () => import('@/views/online/code/index.vue')
				}
			]
		},
		{
			path: '/login',
			name: 'Login',
			component: () => import('@/views/login/index.vue'),
		}
	],
})

export default router
