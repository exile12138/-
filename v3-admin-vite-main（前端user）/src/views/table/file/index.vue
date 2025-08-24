<script lang="ts" setup>
import { reactive, ref, watch, onMounted } from "vue"
import { type CreateOrUpdateTableRequestData, type GetTableData } from "@/api/table/types/table"
import { type FormInstance, type FormRules, ElMessage, ElMessageBox } from "element-plus"
import { Search, Refresh, CirclePlus, Delete, Download, RefreshRight } from "@element-plus/icons-vue"
import { usePagination } from "@/hooks/usePagination"
import { cloneDeep } from "lodash-es"
import { GetSysFileList, UpdateSysFile, SelectSysFile, DeleteSysFile,DownLoadSysFile } from "@/api/file"
defineOptions({
  // 命名当前组件
  name: "我的文件"
})

const loading = ref<boolean>(false)
const { paginationData, handleCurrentChange, handleSizeChange } = usePagination()
// 表格数据模型
const list = ref([
  {
    id: 1,
    name: "",
    bucket_name: "",
    owner_name: "",
    status: 1,
    create_time: ""
  },
  {
    id: 2,
    name: "",
    bucket_name: "",
    owner_name: "",
    status: 1,
    create_time: ""
  }
])
const name = {
  name: ""
}

const searchData = ref(name)
// 定义提交表单数据模型
const defaultForm = {
  id: -1,
  name: "",
  bucket_name:"",
  url: "",
  fileExtension: "",
  status: 1
}
const sysFile = ref(defaultForm)
import {getToken} from "@/utils/cache/cookies"
const headers = {
  token: getToken(), // 从pinia中获取token，在进行文件上传的时候将token设置到请求头中
}
const dialogVisible = ref(false)
const uploadVisible = ref(false)
const uploadAction =ref({
  url:""
})
// import {useUserStore} from "@/store/modules/user"
function uploadFile(){
  uploadVisible.value = true
  // const userStore = useUserStore();
  uploadAction.value.url = "http://localhost:10086/admin/file/minio/fileUpload"
}
// onMounted钩子函数
onMounted(() => {
  fetchData()
})
const fetchData = async () => {
  const { data } = await GetSysFileList()
  list.value = data
}
const ReFresh = async () => {
  const { code, message, data } = await GetSysFileList()
  if (code == 200) {
    ElMessage.success("刷新成功")
    list.value = data
  } else {
    ElMessage.error(message)
  }
}

const handleUpdate = (row: any) => {
  sysFile.value = { ...row } //数据回显
  // 保存后缀
  sysFile.value.fileExtension = sysFile.value.name.substring(sysFile.value.name.lastIndexOf("."))

  sysFile.value.name = sysFile.value.name.substring(0, sysFile.value.name.lastIndexOf("."))
  console.log(sysFile)
  dialogVisible.value = true
}
const handleDelete = async (row: any) => {
  sysFile.value = { ...row }
  ElMessageBox.confirm("此操作将永久删除该文件, 是否继续?", "Warning", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  }).then(async () => {
    const { code } = await DeleteSysFile(sysFile.value)
    if (code == 200) {
      ElMessage.success("删除成功")
    } else {
      ElMessage.error("删除失败")
    }
    fetchData()
  })
}
const submit = async () => {
  // 拼接回后缀
  sysFile.value.name += sysFile.value.fileExtension
  const { code, message } = await UpdateSysFile(sysFile.value)
  if (code === 200) {
    ElMessage.success("操作成功")
    dialogVisible.value = false
    fetchData()
  } else {
    ElMessage.error(message)
    dialogVisible.value = false
    fetchData()
  }
  dialogVisible.value = false
}
const search = async () => {
  console.log(searchData.value.name)
  const { data } = await SelectSysFile(searchData.value)
  list.value = data
}
const refresh = async () => {
  searchData.value.name = ""
  fetchData()
}
const downLoadFile = (row: any) => {
  sysFile.value = { ...row }
  ElMessageBox.confirm("此操作将下载该文件, 是否继续?", "", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "confirm"
  }).then(async () => {
    const {data} = await DownLoadSysFile(sysFile.value)
    // downloadFile1(sysFile.value.url, sysFile.value.name)
    // alert(data)
    downloadFile1(data.url, sysFile.value.name)
  })
}
function downloadFile1(path: string | URL, name: string) {
  const xhr = new XMLHttpRequest()
  xhr.open("get", path)
  xhr.responseType = "blob"
  xhr.send()
  xhr.onload = function () {
    if (this.status === 200 || this.status === 304) {
      const url = URL.createObjectURL(this.response)
      const a = document.createElement("a")
      a.style.display = "none"
      a.href = url
      a.download = name
      document.body.appendChild(a)
      a.click()
      document.body.removeChild(a)
      URL.revokeObjectURL(url)
    }
  }
}
</script>

<template>
  <div class="app-container">
    <!-- <el-card v-loading="loading" shadow="never" class="search-wrapper"> -->
    <el-form ref="searchFormRef" :inline="true" :model="searchData">
      <el-form-item prop="name" label="文件名">
        <el-input v-model="searchData.name" placeholder="请输入" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :icon="Search" @click="search">查询</el-button>
        <el-button :icon="Refresh" @click="refresh">重置</el-button>
      </el-form-item>
    </el-form>
    <!-- </el-card> -->
    <el-card v-loading="loading" shadow="never">
      <div class="toolbar-wrapper">
        <div>
          <!-- FolderAdd -->
          <!-- CirclePlus -->
          <!-- <el-button type="primary" :icon="CirclePlus" @click="dialogVisible = true">上传文件</el-button> -->
          <el-button type="primary" @click="uploadFile">
            <el-icon><FolderAdd /></el-icon>
            上传文件
          </el-button>
          <!-- <el-button type="danger" :icon="Delete">批量删除</el-button> -->
        </div>
        <div>
          <!-- <el-tooltip content="下载">
            <el-button type="primary" :icon="Download" circle />
          </el-tooltip> -->
          <el-tooltip content="刷新当前页">
            <el-button type="primary" :icon="RefreshRight" circle @click="ReFresh()" />
          </el-tooltip>
        </div>
      </div>
      <div class="table-wrapper">
        <el-table :data="list">
          <el-table-column type="selection" width="50" align="center" />
          <el-table-column prop="id" label="文件id" width="100" align="center" />
          <el-table-column prop="name" label="文件名" width="250" align="center">
            <!-- <template #default="scope">
              <el-tag v-if="scope.row.roles === 'admin'" type="primary" effect="plain">admin</el-tag>
              <el-tag v-else type="warning" effect="plain">{{ scope.row.roles }}</el-tag>
            </template> -->
          </el-table-column>
          <el-table-column prop="owner_name" label="拥有者" align="center" />
          <el-table-column prop="status" label="状态" align="center">
            <template #default="scope">
              <el-tag v-if="scope.row.status == 1" type="success" effect="plain">启用</el-tag>
              <el-tag v-else type="danger" effect="plain">禁用</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="create_time" label="创建时间" align="center" />
          <el-table-column fixed="right" label="操作" width="250" align="center">
            <template #default="scope">
              <!-- //@click="handleUpdate(scope.row) -->
              <el-button type="primary" text bg size="small" @click="handleUpdate(scope.row)">修改</el-button>
              <el-button type="danger" text bg size="small" @click="handleDelete(scope.row)">删除</el-button>
              <el-button type="success" text bg size="small" @click="downLoadFile(scope.row)">下载</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
    <!-- 修改 -->
    <el-dialog v-model="dialogVisible" width="30%">
      <el-form ref="formRef" :model="sysFile" label-width="100px" label-position="left">
        <el-form-item prop="name" label="文件名">
          <el-input v-model="sysFile.name" placeholder="请输入" />
        </el-form-item>
        <el-form-item prop="status" label="状态">
          <el-input v-model="sysFile.status" placeholder="请输入" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit" :loading="loading">确认</el-button>
      </template>
    </el-dialog>
    <!-- 上传 -->
    <el-dialog v-model="uploadVisible" width="30%">
      <el-upload
        class="upload-demo"
        drag
        :action="uploadAction.url"
        multiple
        :headers="headers"
      >
        <el-icon class="el-icon--upload"><upload-filled /></el-icon>
        <div class="el-upload__text">Drop file here or <em>click to upload</em></div>
        <template #tip>
          <div class="el-upload__tip">files with a size less than 10GB</div>
        </template>
      </el-upload>
    </el-dialog>
  </div>
</template>

<style lang="scss" scoped>
.search-wrapper {
  margin-bottom: 20px;
  :deep(.el-card__body) {
    padding-bottom: 2px;
  }
}

.toolbar-wrapper {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
}

.table-wrapper {
  margin-bottom: 20px;
}

.pager-wrapper {
  display: flex;
  justify-content: flex-end;
}
</style>

function defineOptions(arg0: { // 命名当前组件 name: string }) { throw new Error("Function not implemented.") }
