// 导入组件
const Layout = () => import('@/layout/index.vue')
const sysRole = () => import('@/views/role/sysRole.vue')

// 导出该组件
export default([
    {
        path: "/role",
        component: Layout,
        name: 'role',
        meta: {
            title: '角色管理',
        },
        icon: 'Location',
        children: [
            {
                path: '/sysRole',
                name: 'sysRole',
                component: sysRole,
                meta: {
                    title: '角色管理',
                },
                hidden: false
            },
        ]
    }
])