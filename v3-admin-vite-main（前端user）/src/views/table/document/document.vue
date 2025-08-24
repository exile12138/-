<script lang="ts" setup>
import { reactive, ref, watch, onMounted } from "vue"
import { type CreateOrUpdateTableRequestData, type GetTableData } from "@/api/table/types/table"
import { type FormInstance, type FormRules, ElMessage, ElMessageBox } from "element-plus"
import { Search, Refresh, CirclePlus, Delete, Download, RefreshRight } from "@element-plus/icons-vue"
import { usePagination } from "@/hooks/usePagination"
import { cloneDeep } from "lodash-es"
import { GetSysFileList, UpdateSysFile, SelectSysFile, DeleteSysFile } from "@/api/file"
import { shareFile } from "@/api/sharefile"
import { findAllRole } from "@/api/sysRole"
import { findAllDept } from "@/api/sysDept"
// import { s } from "node_modules/vitest/dist/reporters-P7C2ytIv"
defineOptions({
  // 命名当前组件
  name: "文档"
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
    create_time: "",
    update_time: "",
    duration_day: -1,
    max_times: "-1",
    dept : [],
    role : [],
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
  status: 1,
  create_time: "",
  update_time: "",
  duration_day: -1,
  max_times: "-1",
  dept : [],
  role : [],
  shareCode: "",
  fileExtension: "",
}
const sysFile = ref(defaultForm)
const dialogVisible = ref(false)
// onMounted钩子函数
onMounted(() => {
  list.value=[]
  fetchData()
})
const documentExtensions = [".txt", ".doc", ".pdf", ".docx"]
const imageExtensions = ['.jpg', '.png', '.gif'];
const videoExtensions = ['.mp4', '.avi', '.mov'];
const fetchData = async () => {
  const { data } = await GetSysFileList()
  console.log(data)
  const filteredList = data.filter((item: { name: string }) => {
    const fileExtension = item.name.slice(item.name.lastIndexOf(".")).toLowerCase()
    // return documentExtensions.includes(fileExtension)
    return !imageExtensions.includes(fileExtension) && !videoExtensions.includes(fileExtension);
  })
  list.value = filteredList
  console.log(filteredList)
}
const ReFresh = async () => {
  const { code, message, data } = await GetSysFileList()
  if (code == 200) {
    ElMessage.success("刷新成功")
    fetchData()
  } else {
    ElMessage.error(message)
  }
}

const handleUpdate = (row: any) => {
  sysFile.value = { ...row } //数据回显
  sysFile.value.dept= []
  sysFile.value.role= []
  sysFile.value.shareCode=""
  sysFile.value.duration_day=-1
  // 保存后缀
  sysFile.value.fileExtension = sysFile.value.name.substring(sysFile.value.name.lastIndexOf("."))

  sysFile.value.name = sysFile.value.name.substring(0, sysFile.value.name.lastIndexOf("."))
  console.log(sysFile)
  
  dialogVisible.value = true
  
}
const submit = async () => {
  console.log(sysFile)
  const parsedValue = parseInt(sysFile.value.max_times)
  if(radio1.value.name === "2"){
    if(isNaN(parsedValue)){
      ElMessage({
      message: '请输入有效数字',
      type: 'warning'
      });
      sysFile.value.max_times=""
      return
    }
    if(parsedValue < 1 || parsedValue > 10){
      ElMessage({
      message: '可分享人数应在1~10人之间',
      type: 'warning'
      });
      sysFile.value.max_times=""
      return
    }
  }
  if (selectedOption.value.name === "部门分享" && sysFile.value.dept.length === 0) {
    // 输出部门不可为空的提示信息
    ElMessage({
      message: '部门不可为空',
      type: 'warning'
    });
    return
  }
  if (selectedOption.value.name === "角色分享" && sysFile.value.role.length === 0) {
    // 输出部门不可为空的提示信息
    ElMessage({
      message: '角色不可为空',
      type: 'warning'
    });
    return
  }
  if(selectedOption.value.name === "验证码分享" && sysFile.value.shareCode === ""){
    ElMessage({
      message: '验证码不可为空',
      type: 'warning'
    });
    return
  }
  if(sysFile.value.duration_day==-1){
    ElMessage({
      message: '有效天数不可为空',
      type: 'warning'
    });
    return
  }
  // 拼接回后缀
  sysFile.value.name += sysFile.value.fileExtension
  const { code, message } = await shareFile(sysFile.value)
  if (code === 200) {
    dialogVisible.value = false
    ElMessage.success("分享成功")
    
    fetchData()
  } else {
    dialogVisible.value = false
    ElMessage.error(message)
    fetchData()
  }
  // dialogVisible.value = false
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
const selectedOption = ref({
  name: "一般分享"
})
const radio1 = ref({
  name: "1"
})
function notice2() {
  radio1.value.name = "2"
}
const Options =ref( [
  {
    roleName: "Option1",
    label: "Option1"
  },
  {
    roleName: "Option2",
    label: "Option2"
  },
  {
    roleName: "Option3",
    label: "Option3"
  },
  {
    roleName: "Option4",
    label: "Option4"
  },
  {
    roleName: "Option5",
    label: "Option5"
  }
])
const Depts =ref( [
  {
    name: "",
    label: ""
  },
  {
    name: "",
    label: ""
  }
])
const handleDeptChange = async ()=>{
  const{data,code,message}=await findAllDept();
  if(code === 200){
    Depts.value=data
    console.log(Depts)
  }else{
    ElMessage.error("message")
  }
}
const handleRoleChange = async ()=>{
  const{data,code,message}=await findAllRole();
  if(code === 200){
    // 清空 Depts 数组
    // Options.length = 0;
    Options.value=data
    console.log(Options)
  }else{
    ElMessage.error("message")
  }
}
</script>

<template>
  <div class="app-container">
    <el-form ref="searchFormRef" :inline="true" :model="searchData">
      <el-form-item prop="name" label="文件名">
        <el-input v-model="searchData.name" placeholder="请输入" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :icon="Search" @click="search">查询</el-button>
        <el-button :icon="Refresh" @click="refresh">重置</el-button>
      </el-form-item>
    </el-form>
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
          <el-table-column prop="id" label="文件id" width="100" align="center" />
          <el-table-column prop="name" label="文件名" width="250" align="center"> </el-table-column>
          <el-table-column prop="owner_name" label="拥有者" align="center" />
          <el-table-column prop="status" label="状态" align="center">
            <template #default="scope">
              <el-tag v-if="scope.row.status == 1" type="success" effect="plain">启用</el-tag>
              <el-tag v-else type="danger" effect="plain">禁用</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="create_time" label="创建时间" align="center" />
          <el-table-column prop="update_time" label="修改时间" align="center" />
          <el-table-column fixed="right" label="操作" width="250" align="center">
            <template #default="scope">
              <el-button type="primary" text bg size="small" @click="handleUpdate(scope.row)">分享</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
    <!-- 分享 -->
    <el-dialog v-model="dialogVisible" width="30%">
      <el-radio-group v-model="selectedOption.name">
        <el-radio-button label="一般分享" />
        <el-radio-button label="部门分享" @change="handleDeptChange"/>
        <el-radio-button label="角色分享" @change="handleRoleChange"/>
        <el-radio-button label="验证码分享" />
      </el-radio-group>

      <!-- 根据选项动态渲染不同的表单内容 -->
      <el-form v-if="selectedOption.name === '一般分享'">
        <el-form-item label="文件id">
          <el-input v-model="sysFile.id" disabled />
        </el-form-item>
        <el-form-item label="文件名">
          <el-input v-model="sysFile.name" disabled />
        </el-form-item>
        <el-form-item label="访问人数">
          <el-radio-group v-model="radio1.name" class="ml-4" label-width="120px">
            <el-radio label="1" size="large">不限制</el-radio>
            <el-radio label="2" size="large" @change="notice2">自定义</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="可分享人数" v-if="radio1.name === '2'">
          <el-input v-model="sysFile.max_times" placeholder="可输入1-10人" />
        </el-form-item>
        <el-form-item label="有效天数">
          <el-radio-group v-model="sysFile.duration_day" class="ml-4" label-width="120px">
            <el-radio label=2147483647 size="large" @change="notice3">不限制</el-radio>
            <el-radio label=365 size="large" @change="notice3">365天</el-radio>
            <el-radio label=7 size="large" @change="notice3">7天</el-radio>
            <el-radio label=1 size="large" @change="notice3">1天</el-radio>
          </el-radio-group>
        </el-form-item>
        <!-- 一般分享表单项 -->
      </el-form>

      <el-form v-else-if="selectedOption.name === '部门分享'">
        <el-form-item label="文件id">
          <el-input v-model="sysFile.id" disabled />
        </el-form-item>
        <el-form-item label="文件名">
          <el-input v-model="sysFile.name" disabled />
        </el-form-item>
        <el-form-item label="访问人数">
          <el-radio-group v-model="radio1.name" class="ml-4" label-width="120px">
            <el-radio label="1" size="large">不限制</el-radio>
            <el-radio label="2" size="large" @change="notice2">自定义</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="可分享人数" v-if="radio1.name === '2'">
          <el-input placeholder="可输入1-10人" v-model="sysFile.max_times"  />
        </el-form-item>
        <el-form-item label="有效天数">
          <el-radio-group v-model="sysFile.duration_day" class="ml-4" label-width="120px">
            <el-radio label=2147483647 size="large" @change="notice3">不限制</el-radio>
            <el-radio label=365 size="large" @change="notice3">365天</el-radio>
            <el-radio label=7 size="large" @change="notice3">7天</el-radio>
            <el-radio label=1 size="large" @change="notice3">1天</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="部门">
          <el-select v-model="sysFile.dept" multiple placeholder="Select" style="width: 240px">
          <el-option v-for="item in Depts" :key="item.name" :label="item.label" :value="item.name" />
          </el-select>
        </el-form-item>
        
        <!-- 部门分享表单项 -->
      </el-form>

      <el-form v-else-if="selectedOption.name === '角色分享'">
        <el-form-item label="文件id">
          <el-input v-model="sysFile.id" disabled />
        </el-form-item>
        <el-form-item label="文件名">
          <el-input v-model="sysFile.name" disabled />
        </el-form-item>
        <el-form-item label="访问人数">
          <el-radio-group v-model="radio1.name" class="ml-4" label-width="120px">
            <el-radio label="1" size="large">不限制</el-radio>
            <el-radio label="2" size="large" @change="notice2">自定义</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="可分享人数" v-if="radio1.name === '2'">
          <el-input v-model="sysFile.max_times" placeholder="可输入1-10人" />
        </el-form-item>
        <el-form-item label="有效天数">
          <el-radio-group v-model="sysFile.duration_day" class="ml-4" label-width="120px">
            <el-radio label=2147483647 size="large" @change="notice3">不限制</el-radio>
            <el-radio label=365 size="large" @change="notice3">365天</el-radio>
            <el-radio label=7 size="large" @change="notice3">7天</el-radio>
            <el-radio label=1 size="large" @change="notice3">1天</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="sysFile.role" multiple placeholder="Select" style="width: 240px">
          <el-option v-for="item in Options" :key="item.roleName" :label="item.label" :value="item.roleName" />
          </el-select>
        </el-form-item>
        <!-- 角色分享表单项 -->
      </el-form>
      <el-form v-else-if="selectedOption.name === '验证码分享'">
        <el-form-item label="文件id">
          <el-input v-model="sysFile.id" disabled />
        </el-form-item>
        <el-form-item label="文件名">
          <el-input v-model="sysFile.name" disabled />
        </el-form-item>
        <el-form-item label="访问人数">
          <el-radio-group v-model="radio1.name" class="ml-4" label-width="120px">
            <el-radio label="1" size="large">不限制</el-radio>
            <el-radio label="2" size="large" @change="notice2">自定义</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="可分享人数" v-if="radio1.name === '2'">
          <el-input v-model="sysFile.max_times" placeholder="可输入1-10人" />
        </el-form-item>
        <el-form-item label="有效天数">
          <el-radio-group v-model="sysFile.duration_day" class="ml-4" label-width="120px">
            <el-radio label=2147483647 size="large" @change="notice3">不限制</el-radio>
            <el-radio label=365 size="large" @change="notice3">365天</el-radio>
            <el-radio label=7 size="large" @change="notice3">7天</el-radio>
            <el-radio label=1 size="large" @change="notice3">1天</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="验证码">
          <el-input v-model="sysFile.shareCode"/>
        </el-form-item>
        <!-- 角色分享表单项 -->
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit" :loading="loading">确认</el-button>
      </template>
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
