<script lang="ts" setup>
import { reactive, ref, watch, onMounted } from "vue"
import { useRouter } from "vue-router"
import { type CreateOrUpdateTableRequestData, type GetTableData } from "@/api/table/types/table"
import { type FormInstance, type FormRules, ElMessage, ElMessageBox,ElNotification } from "element-plus"
import { Search, Refresh, CirclePlus, Delete, Download, RefreshRight } from "@element-plus/icons-vue"
import { usePagination } from "@/hooks/usePagination"
import { cloneDeep } from "lodash-es"
import { GetSysFileList, UpdateSysFile, SelectSysFile, DeleteSysFile } from "@/api/file"
import { shareFile, selectMyShareFiles, selectShareFile,selectUserCanGetFiles } from "@/api/sharefile"
import {state} from "@/api/value"

defineOptions({
  // 命名当前组件
  name: "我收到的分享"
})
const router = useRouter()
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
    url:"",
    create_time: "",
    update_time: "",
    duration_day: -1,
    max_times: 1,
    dept: [],
    role: [],
    shareCode: ""
  }
])
const name = {
  name: ""
}

const searchData = ref(name)
// 定义提交表单数据模型
const defaultForm = {
  id: 1,
  name: "",
  bucket_name: "",
  owner_name: "",
  url: "",
  status: 1,
  create_time: "",
  update_time: "",
  duration_day: -1,
  max_times: 1,
  dept: [],
  role: [],
  shareCode: "",
  fileExtension: ""
}
const sysFile = ref(defaultForm)
const dialogVisible = ref(false)
const shareSize = ref("")
// onMounted钩子函数
onMounted(() => {
  fetchData()
})
const fetchData = async () => {
  list.value=[]
  const { data } = await selectUserCanGetFiles()
  list.value = data
  console.log(data)
}
const ReFresh = async () => {
  fetchData()
}
function Notice(){
  ElNotification({
  title: "点击成功",
  type: "success",
  dangerouslyUseHTMLString: true,
  message:
    "即将跳转至PDF预览模块查看",
  duration: 0,
  position: "bottom-right"
})
}
const handleView = async (row: any) => {
  sysFile.value = { ...row }
  state.source=sysFile.value.url
  Notice()
  await sleep(1000)
  router.push('/PDF/PDF-view');
  // alert("点击成功，请至PDF预览模块查看")
}
const search = async () => {
  const { data } = await selectShareFile(searchData.value)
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
  }).then(() => {
    downloadFile1(sysFile.value.url, sysFile.value.name)
  })
}
async function downloadFile1(path: string | URL, name: string) {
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
  await sleep(500)
  ElMessage.success("下载成功")
}
function sleep(ms: number | undefined) {
  return new Promise((resolve) => setTimeout(resolve, ms))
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
        <div></div>
        <div>
          <el-tooltip content="刷新当前页">
            <el-button type="primary" :icon="RefreshRight" circle @click="ReFresh()" />
          </el-tooltip>
        </div>
      </div>
      <div class="table-wrapper">
        <el-table :data="list">
          <el-table-column type="selection" width="50" align="center" />
          <!-- <el-table-column prop="id" label="文件id" width="100" align="center" /> -->
          <el-table-column prop="name" label="文件名" width="250" align="center"> </el-table-column>
          <el-table-column prop="owner_name" label="分享者" align="center" />
          <el-table-column prop="start_time" label="开始时间" align="center" />
          <el-table-column prop="duration_day" label="有效天数" align="center" >
          <template #default="scope">
            {{ scope.row.duration_day === 2147483647 ? "永久" : scope.row.duration_day }}
          </template>
          </el-table-column>
          <el-table-column fixed="right" label="操作" width="250" align="center">
            <template #default="scope">
              <!-- v-if="scope.row.name.endsWith('.pdf')" -->
              <el-button v-if="scope.row.name.endsWith('.pdf')" type="primary" text bg size="small" @click="handleView(scope.row)">查看</el-button>
              <el-button type="success" text bg size="small" @click="downLoadFile(scope.row)">下载</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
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
