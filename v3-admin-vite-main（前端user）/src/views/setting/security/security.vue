<script lang="ts" setup>
import { reactive, ref, watch, onMounted } from "vue"
import { type CreateOrUpdateTableRequestData, type GetTableData } from "@/api/table/types/table"
import { type FormInstance, type FormRules, ElMessage, ElMessageBox } from "element-plus"
import { Search, Refresh, CirclePlus, Delete, Download, RefreshRight } from "@element-plus/icons-vue"
import { usePagination } from "@/hooks/usePagination"
import { cloneDeep } from "lodash-es"
import { GetSysFileList, UpdateSysFile, SelectSysFile, DeleteSysFile } from "@/api/file"
import { shareFile, selectMyShareFiles, selectShareFile } from "@/api/sharefile"
import { getUserInfoApi } from "@/api/login"
import { UpdateSysUser,Update_Security_SysUser } from "@/api/setting"
defineOptions({
  // 命名当前组件
  name: "安全设置"
})

const loading = ref<boolean>(false)
const { paginationData, handleCurrentChange, handleSizeChange } = usePagination()
/** 获取用户详情 */
const getInfo = async () => {
  const { data } = await getUserInfoApi()
  sysUser.value = data
  // sysUser.value.password=""
  remian.value=sysUser.value.password
  console.log(sysUser)
}
onMounted(() => {
  getInfo()
})
const defaultForm = {
  id: -1,
  userName: '',
  name: '',
  phone: '',
  password: '',
  email: '',
  description: '',
  avatar: '',
  status: ''
}
const sysUser = ref(defaultForm)

const submit = async () => {
  console.log(sysUser.value)
  const { data, code, message } = await UpdateSysUser(sysUser.value)
  if (code === 200) {
    ElMessage.success("修改成功")
    const { data } = await getUserInfoApi()
    sysUser.value = data
  } else {
    ElMessage.error(message)
  }
}
const dialogVisible =ref(false)
const remian =ref("")
const confim_remian = ref("")
function changedialogVisible(){
  dialogVisible.value=true
  // sysUser.value.password=""
  remian.value=""
}
async function save_password(){
  if (remian.value === confim_remian.value) {
    // console.log("Passwords match!");
    // alert("Passwords match!");

    sysUser.value.password=confim_remian.value;
    // sysUser.value.password=remian.value;
    alert(sysUser.value.password)
    const { code } = await Update_Security_SysUser(sysUser.value);
    if(code==200){
      alert("修改成功！");
      getInfo();
    }
    else{
      alert("修改失败！");
    }
    dialogVisible.value=false
    remian.value=""
    confim_remian.value=""
    // 这里可以添加其他处理逻辑，比如保存密码
  } else {
    // console.log("Passwords do not match!");
    alert("Passwords do not match!");
   
    // 这里可以添加其他处理逻辑，比如提示用户输入不一致
  }
}
</script>

<template>
  <div class="app-container">
    <!-- <el-card v-loading="loading" shadow="never" class="search-wrapper"> -->
    <el-form label-width="120px">
      <el-form-item label="昵称">
        <el-input v-model="sysUser.name" style="width: 300px" disabled/>
      </el-form-item>
      <el-form-item label="个性签名">
        <el-input v-model="sysUser.description" type="textarea" style="width: 300px" disabled/>
      </el-form-item>
      <el-form-item label="密码">
        <el-input v-model="sysUser.password" type="password" style="width: 300px" disabled>
          <template #append>
            <el-button type="info" @click="changedialogVisible">更改</el-button>
          </template>
        </el-input>
      </el-form-item>
      <el-form-item label="手机号">
        <el-input v-model="sysUser.phone" style="width: 300px" disabled>
          <template #append>
            <el-button type="info">更改</el-button>
          </template>
        </el-input>
      </el-form-item>
      <el-form-item label="邮箱号">
        <el-input v-model="sysUser.email" style="width: 300px" disabled placeholder="无">
          <template #append>
            <el-button type="info">更改</el-button>
          </template>
        </el-input>
      </el-form-item>
    </el-form>
    <!-- </el-card> -->
    <!-- 修改密码 -->
    <el-dialog v-model="dialogVisible" width="30%">
      <el-form ref="formRef" :model="sysUser" label-width="120px" label-position="left">
        <el-form-item prop="userName" label="用户名">
          <el-input v-model="sysUser.userName" disabled style="width: 240px"/>
        </el-form-item>
        <el-form-item prop="password" label="新密码">
          <el-input v-model="remian" type="password" show-password  placeholder="请输入" style="width: 240px"/>
        </el-form-item>
        <el-form-item prop="password" label="再次输入新密码">
          <el-input v-model="confim_remian" type="password" show-password placeholder="请输入" style="width: 240px"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save_password">确认</el-button>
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
