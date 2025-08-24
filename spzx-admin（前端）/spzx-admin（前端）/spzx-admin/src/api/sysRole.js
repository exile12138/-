import request from '@/utils/request'
const base_api='/admin/system/sysRole'
// 角色列表接口
export const GetSysRoleByPage = (current,limit,queryDto) => {
  return request({
    url: `${base_api}/findByPage/${current}/${limit}`,
    method: 'post',
    //接口@RequestBody 前端使用data: 名称,以json格式传递
    //没有注解，前端params:名称,一普通格式传递
    data:queryDto,
  })
}
// 添加角色接口
export const SaveSysRole = (data) => {
  return request({
    url: `${base_api}/saveSysRole`,
    method: 'post',
    data,
  })
}
//修改角色updateSysRole
export const UpdateSysRole = (data) => {
  return request({
    url: `${base_api}/updateSysRole`,
    method: 'put',
    data,
  })
}
// 删除角色
export const DeleteSysRoleById = (roleId) => {
  return request({
      url: '/admin/system/sysRole/deleteById/' + roleId,
      method: 'delete'
  })
}
// 查询所有的角色数据
export const GetAllRoleList = (userId) => {
  return request({
      url: '/admin/system/sysRole/findAllRoles/'+userId,
      method: 'get'
  })
}
// 查询指定角色所对应的菜单id
export const GetSysRoleMenuIds = (roleId) => {
  return request({
      url: "/admin/menu/sysRoleMenu/findSysRoleMenuByRoleId/"+ roleId,
      method: 'get'
  })
}
// 根据角色分配菜单请求方法
export const DoAssignMenuIdToSysRole = (assignMenuDto) => {
  return request({
      url: "/admin/menu/sysRoleMenu/doAssign",
      method: 'post',
      data: assignMenuDto
  })
}