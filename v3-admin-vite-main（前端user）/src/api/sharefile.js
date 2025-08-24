import { request } from "@/utils/service"
// 文件分享
export const shareFile = (data) => {
    return request({
      url: `/admin/file/minio/shareFile`,
      method: "post",
      data
    })
}
//查找我的分享
export const selectMyShareFiles = () => {
  return request({
    url: `/admin/file/minio/selectMyShareFiles`,
    method: "put",
  })
}
//搜索框搜索
export const selectShareFile = (searchData) => {
  return request({
    url: `/admin/file/minio/selectShareFile`,
    method: "put",
    data: searchData
  })
}
//查找我的分享
export const selectUserCanGetFiles = () => {
  return request({
    url: `/admin/file/minio/selectUserCanGetFiles`,
    method: "put",
  })
}
