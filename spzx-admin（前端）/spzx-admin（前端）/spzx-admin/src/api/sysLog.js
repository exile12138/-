import request from '@/utils/request'
// 分页列表
export const selectAllLogs = (pageNum,pageSize) => {
    return request({
        url: `/admin/system/sysLog/selectAllLogs/${pageNum}/${pageSize}`,
        method: 'get',
    })
}