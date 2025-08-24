// 导入组件
const Layout = () => import('@/layout/index.vue')
const sysDept = () => import('@/views/dept/sysDept.vue')
// 导出该组件
export default([
    {
        path: "/dept",
        component: Layout,
        name: 'dept',
        meta: {
            title: '部门管理',
        },
        icon: 'Location',
        children: [
            {
                path: '/sysDept',
                name: 'sysDept',
                component: sysDept,
                meta: {
                    title: '部门管理',
                },
                hidden: false
            },
            
        ]
    }
])