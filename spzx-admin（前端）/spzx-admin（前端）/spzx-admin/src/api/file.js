import request from '@/utils/request'
const api_name = '/admin/file/minio'
// 分页列表
export const FindNodes = () => {
    return request({
        url: `${api_name}/findAll`,
        method: 'get',
    })
}
// 保存信息
export const SaveMinio = sysMinio => {
    return request({
        url: `${api_name}/createBucket`,
        method: 'post',
        data: sysMinio,
    })
}
//下载文件
export const downloadFile=(bucketName,folderName,fileName)=>{
    return request({
        url:`${api_name}/downloadFile/${bucketName}/${folderName}/${fileName}`,
        method:'get',
        responseType: 'blob',
    })
}
//创建文件夹
export const createfolder=(sysMinio,bucketName)=>{
    return request({
        url:`${api_name}/createFolder/${bucketName}`,
        method:'post',
        data: sysMinio,
    })
}
//删除文件夹
export const deletefolder=(bucketName,folderName)=>{
    return request({
        url:`${api_name}/deleteFolder/${bucketName}/${folderName}`,
        method:'post',
    })
}