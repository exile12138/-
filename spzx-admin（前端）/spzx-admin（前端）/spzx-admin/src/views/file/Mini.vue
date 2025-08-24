<template>
  <el-upload
    v-model:file-list="fileList"
    class="upload-demo"
    action="http://localhost:10086/admin/file/minio/fileUpload/test"
    :on-preview="handlePreview"
    :on-remove="handleRemove"
    :before-remove="beforeRemove"
    :limit="10"
    :on-exceed="handleExceed"
    :before-upload="beforeUpload"
    :headers="headers"
  >
    <el-button type="primary">上传文件测试</el-button>
    <template #tip>
      <div class="el-upload__tip">
        jpg/png/mp4 files with a size less than 10GB.
      </div>
    </template>
  </el-upload>
  <!-- <el-button type="primary" @click="openNewTab">访问nacos</el-button> -->
  <el-button type="primary" @click="downLoadFile">下载文件测试</el-button>
  <el-button type="primary" @click="createFolder">创建文件夹测试</el-button>
  <el-button type="primary" @click="deleteFolder">删除文件夹测试</el-button>
  
</template>
<script lang="ts" setup>
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { UploadProps, UploadUserFile } from 'element-plus'
import {createfolder,deletefolder} from '@/api/file'
const openNewTab = () => {
  // 定义要打开的网址
  const url = 'http://192.168.171.1:8848/nacos/index.html'
  // 使用window.open()打开新标签页
  window.open(url, '_blank')
}
const downLoadFile=()=> {
    // 获取要下载文件的链接
    const fileUrl = 'http://127.0.0.1:9000/admin/PDF_321185502.pdf';
    // http://127.0.0.1:9000/123/基于SpringBoot和...的友为交流社区的设计与实现_孙洪盼.pdf
    // http://127.0.0.1:9000/admin/PDF_321185502.pdf
    //http://127.0.0.1:9000/test/上机考场位置示意图.pdf
    // 创建一个隐藏的<a>元素
    const link = document.createElement('a');
    link.style.display = 'none';
    link.href = fileUrl;

    // 设置下载文件的文件名
    link.setAttribute('download', 'PDF_321185502.pdf');

    // 将<a>元素添加到页面中
    document.body.appendChild(link);

    // 模拟点击<a>元素以触发下载
    link.click();

    // 移除<a>元素
    document.body.removeChild(link);
}
const defaultForm={
  id: '',
  name:'ws',
  url:'',
  parentId:0,
  attribute:1,
  sortValue:0,
  status:1,
}
const sysMinio=ref(defaultForm)
const createFolder=async () =>{
  const { code, message, data } =await createfolder(sysMinio.value,'test')
  if (code === 200) {
    ElMessage.success('操作成功')
  } else {
    ElMessage.error(message)
  }
}
const deleteFolder=async () =>{
  const { code, message, data } =await deletefolder('test','ws')
  if (code === 200) {
    ElMessage.success('操作成功')
  } else {
    ElMessage.error(message)
  }
}
const fileList = ref<UploadUserFile[]>([
  {
    name: '',
    url: '',
  },
])

const handleRemove: UploadProps['onRemove'] = (file, uploadFiles) => {
  console.log(file, uploadFiles)
}

const handlePreview: UploadProps['onPreview'] = uploadFile => {
  console.log(uploadFile)
}

const handleExceed: UploadProps['onExceed'] = (files, uploadFiles) => {
  ElMessage.warning(
    `The limit is 3, you selected ${files.length} files this time, add up to ${
      files.length + uploadFiles.length
    } totally`
  )
}

const beforeRemove: UploadProps['beforeRemove'] = (uploadFile, uploadFiles) => {
  return ElMessageBox.confirm(
    `Cancel the transfer of ${uploadFile.name} ?`
  ).then(
    () => true,
    () => false
  )
}

const beforeUpload: UploadProps['beforeUpload'] = file => {
  const fileSize = file.size / 1024 / 1024 // 获取文件大小，单位为KB
  const maxSize = 5000 // 设置最大文件大小限制，单位为MB
  if (fileSize > maxSize) {
    ElMessage.error(`File size exceeds the limit (${maxSize}KB)`)
    return false // 阻止上传
  }
  return true // 允许上传
}
//上传文件
import { useApp } from '@/pinia/modules/app'
const headers = {
  token: useApp().authorization.token, // 从pinia中获取token，在进行文件上传的时候将token设置到请求头中
}
</script>
