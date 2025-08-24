import { SvgIcon } from '@/global-components'

// 导入组件
const Layout = () => import('@/layout/index.vue')
const Mini = ()=>import('@/views/file/Mini.vue')
const Minio=()=>import('@/views/file/Hdfs.vue')
// 导出该组件
export default([
    {
        path: "/file",
        component: Layout,
        name: 'file',
        meta: {
            title: '网盘管理',
        },
        icon: 'Location',
        children: [
            {
                path: '/Minio',
                name: 'MinioDisk',
                component: Minio,
                meta: {
                    title: 'Minio网盘',
                },
                hidden: false
            },
            
        ]
       
    }
])