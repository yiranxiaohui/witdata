import { title } from 'process'
import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
	history: createWebHistory(import.meta.env.BASE_URL),
	routes: [
		{
			path: '/',
			name: 'Index',
			redirect: '/home',
			component: () => import("@/views/index.vue"),
			children: [
				{
					path: '/home',
					name: 'Home',
					component: () => import('@/views/home/index.vue'),
					meta: { title: '首页' }
				},
				{
					path: '/user',
					name: 'User',
					component: () => import('@/views/user/index.vue'),
					meta: { title: '用户管理' }
				},
				{
					path: '/perm',
					name: 'Perm',
					component: () => import('@/views/perm/index.vue'),
					meta: { title: '权限管理' }
				},
				{
					path: '/role',
					name: 'Role',
					component: () => import('@/views/role/index.vue'),
					meta: { title: '角色管理' }
				},
				{
					path: '/docker',
					name: 'Docker',
					redirect: { name: "DockerInstance"},
					meta: { title: 'Docker管理' },
					children: [
						{
							path: 'instance',
							name: 'DockerInstance',
							component: () => import('@/views/docker/instance/index.vue'),
							meta: { title: '实例管理' }
						},
						{
							"path": 'container',
							"name": 'DockerContainer',
							component: () => import('@/views/docker/container/index.vue'),
							meta: { title: '容器管理' }
						},
						{
							"path": 'image',
							"name": 'DockerImage',
							component: () => import('@/views/docker/image/index.vue'),
							meta: { title: '镜像管理' }
						},
					]
				},
				{
					"path": '/code',
					"name": 'OnlineCode',
					redirect: { name: "OnlineCodeEnvironment" },
					meta: { title: '在线编程' },
					children: [
						{
							path: "environment",
							name: "OnlineCodeEnvironment",
							component: () => import('@/views/code/environment/index.vue'),
							meta: { title: '环境管理' }
						},
					]
				},
				{
					path: "/system/version",
					name: "SystemVersion",
					component: () => import('@/views/system/version/index.vue')
				},
				{
					path: "/system/notice",
					name: "SystemNotice",
					component: () => import('@/views/system/notice/index.vue')
				},
				{
					path: "/system/tag",
					name: "SystemTag",
					component: () => import('@/views/system/tag/index.vue')
				},
				{
					path: "/subject",
					name: "Subject",
					redirect: { name: "SubjectSet" },
					children: [
						{
							path: "/subject/list",
							name: "SubjectList",
							component: () => import("@/views/subject/index.vue")
						},
						{
							path: "/subject/set",
							name: "SubjectSet",
							component: () => import("@/views/subject/set/index.vue")
						}
					]
				}
			]
		},
		{
			path: '/login',
			name: 'Login',
			component: () => import('@/views/auth/login/index.vue'),
		}
	],
})

export default router
