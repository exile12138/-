

// 导入组件
const Layout = () => import('@/layout/index.vue')
//const sysRole = () => import('@/views/system/sysRole.vue')
const sysLog = () => import('@/views/system/sysLog.vue')
const sysMenu = () => import('@/views/system/sysMenu.vue')
const sysNacos = ()=>import('@/views/system/sysNacos.vue')
const sysDurid = ()=>import('@/views/system/sysDurid.vue')
const sysMinio=()=>import('@/views/system/sysMinio.vue')
// 导出该组件
export default([
    {
        path: "/system",
        component: Layout,
        name: 'system',
        meta: {
            title: '系统管理',
        },
        icon: 'Location',
        children: [
            {
                path: '/sysNacos',
                name: 'sysNacos',
                component: sysNacos,
                meta: {
                    title: 'Nacos注册配置中心',
                },
                hidden: false
            },
            {
                path: '/sysDurid',
                name: 'sysDurid',
                component: sysDurid,
                meta: {
                    title: 'SQL监控',
                },
                hidden: false
            },
            {
                path: '/sysMinio',
                name: 'sysMinio',
                component: sysMinio,
                meta: {
                    title: 'Minio',
                },
                hidden: false
            },
            {
                path: '/sysLog',
                name: 'sysLog',
                component: sysLog,
                meta: {
                    title: '日志管理',
                },
                hidden: false
            },
            {
                path: '/menu',
                name: 'sysMenu',
                component: sysMenu,
                meta: {
                    title: '菜单管理',
                },
                hidden: false
            }
        ]
    }
])