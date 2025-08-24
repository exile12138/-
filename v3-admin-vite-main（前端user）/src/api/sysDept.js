import { request } from "@/utils/service"
// 查询所有部门
export const findAllDept = () => {
    return request({
      url: `/admin/dept/findALLMainDepts`,
      method: "get",
    })
}