<script lang="ts" setup>
import { useFetchSelect } from "@/hooks/useFetchSelect"
import { getSelectDataApi } from "@/api/hook-demo/use-fetch-select"
import { reactive, ref, watch, onMounted } from "vue"
import { getUserInfoApi } from "@/api/login"
const defaultForm = {
  userName: "",
  name: "",
  phone: "",
  password: "",
  description: "",
  email: "",
  avatar: "",
  status: ""
}
const sysUser = ref(defaultForm)
/** 获取用户详情 */
const getInfo = async () => {
  const { data } = await getUserInfoApi()
  sysUser.value = data
  console.log(sysUser)
}
onMounted(()=>{
  getInfo()
})
</script>

<template>
  <div class="app-container"></div>
  <div class="container">
    <div class="form-wrapper">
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
          <el-input v-model="sysUser.email" style="width: 300px" disabled placeholder="无"/>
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
    </div>
  </div>
</template>
<style scoped>
.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
}
.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
.container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 50vh; /* 可以根据需要调整高度 */
}

.form-wrapper {
  width: 100%; /* 可以根据需要调整表单的宽度 */
}
</style>
