import { request } from "@/utils/service"
// 查询所有角色
export const findAllRole = () => {
    return request({
      url: `/admin/system/sysRole/findAllRole`,
      method: "get",
    })
}