<template>
  <!---搜索表单-->
  <div class="search-div">
    <el-input
      v-model="input1"
      style="width: 240px"
      size="large"
      placeholder="查找日志"
      :prefix-icon="Search"
    />
    <el-button type="primary" :icon="Search" style="margin-left: 10px;">
      <el-icon><Search /></el-icon>
      搜索
    </el-button>
  </div>

  <!---数据表格-->
  <el-table :data="list" style="width: 100%">
    <el-table-column prop="title" label="模块标题" />
    <el-table-column prop="method" label="方法名称" />
    <el-table-column prop="requestMethod" label="请求方式" />

    <el-table-column prop="operName" label="操作人员" />
    <!-- <el-table-column prop="status" label="状态" #default="scope">
      {{ scope.row.status == 0 ? '正常' : '停用' }}
    </el-table-column> -->
    <el-table-column prop="status" label="状态" v-slot="{ row }">
      <el-tag :type="row.status === 0 ? 'success' : 'danger'">
        {{ row.status === 0 ? '正常' : '异常' }}
      </el-tag>
    </el-table-column>
    <el-table-column prop="operIp" label="主机地址" />
    <el-table-column prop="operParam" label="返回参数" />
    <el-table-column prop="createTime" label="操作时间" />
  </el-table>
  <el-pagination
    v-model:current-page="pageParams.page"
    v-model:page-size="pageParams.limit"
    :page-sizes="[3,5,10, 20, 50, 100]"
    @size-change="fetchData"
    @current-change="fetchData"
    layout="total, sizes, prev, pager, next"
    :total="total"
  />

</template>

<script setup>
import { ref, onMounted } from 'vue'
import {selectAllLogs} from '@/api/sysLog'
// const userRoleIds = ref([])



// 表格数据模型
const list = ref([
  {
    id: 1,
    title: '',
    method: '',
    requestMethod: '',
    operName: '',
    operIp: '',
    status: 1,
    operParam: '',
    createTime: ''
  },
  {
    id: 2,
    title: '',
    method: '',
    requestMethod: '',
    operName: '',
    operIp: '',
    status: 1,
    operParam: '',
    createTime: ''
  },
])
// onMounted钩子函数
onMounted(() => {
  fetchData()
})
// 分页条数据模型
const total = ref(0)
//分页数据
const pageParamsForm = {
  page: 1, // 页码
  limit: 10, // 每页记录数
}
const pageParams = ref(pageParamsForm)
// 定义分页查询方法
const fetchData = async () => {
  // 请求后端接口进行分页查询
  // alert(pageParams.value.page+','+pageParams.value.limit)
  const { code, message, data } = await selectAllLogs(
    pageParams.value.page,
    pageParams.value.limit
  )
  
  list.value = data.list
  // list.value = data.list
  total.value = data.total
}
</script>

<style scoped>
.search-div {
  margin-bottom: 10px;
  padding: 10px;
  border: 1px solid #ebeef5;
  border-radius: 3px;
  background-color: #fff;
}
.tools-div {
  margin: 10px 0;
  padding: 10px;
  border: 1px solid #ebeef5;
  border-radius: 3px;
  background-color: #fff;
}
.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
}
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
</style>