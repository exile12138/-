import { request } from "@/utils/service"
// 文件查询
export const GetSysFileList = () => {
  return request({
    url: `/admin/file/minio/selectALLFiles`,
    method: "get"
  })
}
// 文件修改
export const UpdateSysFile = (data) => {
  return request({
    url: `/admin/file/minio/renameFile`,
    method: "put",
    data
  })
}
// 文件查询
export const SelectSysFile = (searchData) => {
  return request({
    url: `/admin/file/minio/selectFile`,
    method: "put",
    data: searchData
  })
}
// 文件删除
export const DeleteSysFile = (data) => {
  return request({
    url: `/admin/file/minio/deleteFile`,
    method: "delete",
    data
  })
}
//文件下载
export const DownLoadSysFile = (sysFile) => {
  return request({
    url: `/admin/file/minio/FileDownLoad`,
    method: "put",
    data:sysFile
  })
}
