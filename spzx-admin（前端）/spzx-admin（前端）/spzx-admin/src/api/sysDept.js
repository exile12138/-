import request from '@/utils/request'

const api_name = '/admin/dept'
// 分页列表
export const FindNodes = () => {
    return request({
        url: `${api_name}/findNodes`,
        method: 'get',
    })
}
// 保存信息
export const SaveDept = sysDept => {
    return request({
        url: `${api_name}/save`,
        method: 'post',
        data: sysDept,
    })
}

// 修改信息
export const UpdateSysDeptById = sysDept => {
    return request({
        url: `${api_name}/updateById`,
        method: 'put',
        data: sysDept,
    })
}

// 根据id删除数据
export const RemoveSysDeptById = id => {
    return request({
        url: `${api_name}/removeById/${id}`,
        method: 'delete',
    })
}