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
import { UpdateSysUser } from "@/api/setting"
defineOptions({
  // 命名当前组件
  name: "基本设置"
})

const loading = ref<boolean>(false)
const { paginationData, handleCurrentChange, handleSizeChange } = usePagination()
/** 获取用户详情 */
const getInfo = async () => {
  const { data } = await getUserInfoApi()
  sysUser.value = data
  console.log(sysUser)
}
onMounted(() => {
  getInfo()
})
const defaultForm = {
  id: -1,
  userName: "",
  name: "",
  phone: "",
  password: "",
  description: "",
  avatar: "",
  status: ""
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
  // console.log(sysUser.value)
  // ElMessageBox.confirm("此操作将修改用户信息, 是否继续?", "", {
  //   confirmButtonText: "确定",
  //   cancelButtonText: "取消",
  //   type: "confirm"
  // }).then(async () => {
  //   // sysUser.value = { ...row }
  //   console.log(sysUser)
  //   const { data, code, message } = await UpdateSysUser(sysUser.vaule)
  //   if (code === 200) {
  //     ElMessage.success("修改成功")
  //     getInfo()
  //   } else {
  //     ElMessage.error(message)
  //   }
  // })
}
</script>

<template>
  <div class="app-container">
    <!-- <el-card v-loading="loading" shadow="never" class="search-wrapper"> -->
    <el-form label-width="120px">
      <el-form-item label="昵称">
        <el-input v-model="sysUser.name" style="width: 300px" />
      </el-form-item>
      <el-form-item label="个性签名">
        <el-input v-model="sysUser.description" type="textarea" style="width: 300px" />
      </el-form-item>

      <el-form-item label="手机号">
        <el-input v-model="sysUser.phone" style="width: 300px" disabled>
          <!-- <template #append>
              <el-button type="info">更改</el-button>
            </template> -->
        </el-input>
      </el-form-item>
      <el-form-item label="邮箱号">
        <el-input v-model="sysUser.email" style="width: 300px" disabled placeholder="无" />
      </el-form-item>
      <el-form-item label="头像">
        <el-upload
          class="avatar-uploader"
          action="http://localhost:8501/admin/system/fileUpload"
          :show-file-list="false"
          :on-success="handleAvatarSuccess"
          :headers="headers"
        >
          <img v-if="sysUser.avatar" :src="sysUser.avatar" class="avatar" />
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submit">保存</el-button>
        <el-button @click="dialogVisible = false">取消</el-button>
      </el-form-item>
    </el-form>
    <!-- </el-card> -->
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
