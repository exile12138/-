// 导入组件
const Layout = () => import('@/layout/index.vue')
const sysUser = () => import('@/views/user/sysUser.vue')

// 导出该组件
export default([
    {
        path: "/user",
        component: Layout,
        name: 'user',
        meta: {
            title: '用户管理',
        },
        icon: 'Location',
        children: [
            {
                path: '/sysUser',
                name: 'sysUser',
                component: sysUser,
                meta: {
                    title: '用户',
                },
                hidden: false
            },
            // {
            //     path: '/sysUser',
            //     name: 'sysUser',
            //     component: sysUser,
            //     meta: {
            //         title: '用户',
            //     },
            //     hidden: false
            // },
        ]
    }
])