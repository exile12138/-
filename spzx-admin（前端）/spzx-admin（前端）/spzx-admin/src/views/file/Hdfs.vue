<template>
  <div class="search-div">
    <el-input
      v-model="input1"
      style="width: 240px"
      size="large"
      placeholder="查找桶"
      :prefix-icon="Search"
    />
    <el-button type="primary" :icon="Search" style="margin-left: 10px;">
      <el-icon><Search /></el-icon>
      搜索
    </el-button>
  </div>
  <div class="tools-div">
    <el-button type="success" size="small" @click="addShow">创建桶</el-button>
  </div>
  

  <el-table
    :data="list"
    style="width: 100%; margin-bottom: 20px"
    row-key="id"
    border
    default-expand-all
  >
    <el-table-column prop="name" label="名字" />
    <el-table-column prop="url" label="地址" />
    <!-- <el-table-column prop="status" label="状态" #default="scope">
      {{ scope.row.status == 1 ? '正常' : '停用' }}
    </el-table-column> -->
    <el-table-column prop="status" label="状态" v-slot="{ row }">
      <el-tag :type="row.status === 1 ? 'success' : 'danger'">
        {{ row.status === 1 ? '正常' : '停用' }}
      </el-tag>
    </el-table-column>
    <el-table-column prop="create_time" label="创建时间" />

    <el-table-column label="操作" align="center" width="280">
      <el-button type="success" size="small">查看</el-button>
      <el-button type="primary" size="small">修改</el-button>
      <el-button type="danger" size="small">删除</el-button>
    </el-table-column>
  </el-table>
  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="30%">
    <el-form label-width="120px">
      <el-form-item label="桶名称">
        <el-input v-model="sysMinio.name" />
      </el-form-item>
      <el-form-item label="排序">
        <el-input v-model="sysMinio.sort_value" />
      </el-form-item>
      <el-form-item label="状态">
        <el-radio-group v-model="sysMinio.status">
          <el-radio :label="1">正常</el-radio>
          <el-radio :label="0">停用</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="save">提交</el-button>
        <el-button @click="dialogVisible = false">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script setup>
//引入调用的方法
import { ref,onMounted } from 'vue'
import { FindNodes, SaveMinio } from '@/api/file'
import { ElMessage } from 'element-plus'
// 定义表格数据模型
const list = ref([{
  id: '',
  name: '',
  url: '',
  parentId:0,
  attribute:0,
  sort_value: 1,
  status: 1,
  create_time:""
}])
onMounted(() => {
  fetchData()
})
const fetchData = async () => {
  const { code, data, message } = await FindNodes()
  list.value = data
}
//页面表单数据
const defaultForm = {
    id: '',
    name: '',
    url: '',
    parentId:0,
    attribute:0,
    sortValue: 1,
    status: 1,
    
}
// 表单响应式数据模型对象
const sysMinio = ref(defaultForm)

// 定义添加表单菜单表单相关数据模型
const dialogTitle = ref('添加')
const dialogVisible = ref(false)
const save = async () =>{
  sysMinio.value.attribute=0
  await SaveMinio(sysMinio.value)
  dialogVisible.value = false
  ElMessage.success('操作成功')
  fetchData()
}
//进入添加
const addShow = (row) => {
  // sysMinio.value = {}
  dialogVisible.value = true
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
</style>
  