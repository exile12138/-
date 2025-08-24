import request from '@/utils/request'
const base_api='/admin/system/sysUser'
// 用户列表接口
export const GetSysUserListByPage = (pageNum,pageSize,queryDto) => {
    return request({
      url: `${base_api}/findByPage/${pageNum}/${pageSize}`,
      method: 'get',
      //接口@RequestBody 前端使用data: 名称,以json格式传递
      //没有注解，前端params:名称,一普通格式传递
      params:queryDto,
    })
}
// 新增用户的方法
export const SaveSysUser = (data) => {
    return request({
        url: "/admin/system/sysUser/saveSysUser",
        method: "post",
        data
    })
}
//修改用户的方法
export const UpdateSysUser = (sysUser) => {
    return request({
        url: "/admin/system/sysUser/updateSysUser",
        method: "put",
        data: sysUser
    })
}
// 根据id删除用户
export const DeleteSysUserById = (userId) => {
    return request({
        url: "/admin/system/sysUser/deleteById/" + userId,
        method: 'delete'
    })
}
// 给用户分配角色请求
export const DoAssignRoleToUser = (assginRoleVo) => {
    return request({
        url: "/admin/system/sysUser/doAssign",
        method: 'post',
        data: assginRoleVo
    })
}