import { request } from "@/utils/service"
// 修改用户信息(base)
export const UpdateSysUser = (sysUser) => {
  return request({
    url: "/admin/index/updateUserInfo",
    method: "put",
    data: sysUser
  })
}
// 修改用户信息(security)
export const Update_Security_SysUser = (sysUser) => {
  return request({
    url: "/admin/system/sysUser/updateSysUser",
    method: "put",
    data: sysUser
  })
}