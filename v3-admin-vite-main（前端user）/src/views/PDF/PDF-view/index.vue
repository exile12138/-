<script setup>
import VuePdfEmbed from "vue-pdf-embed"
import { onMounted, ref } from "vue"
import { state } from "@/api/value.js"
// essential styles
import "vue-pdf-embed/dist/style/index.css"

// optional styles
import "vue-pdf-embed/dist/style/annotationLayer.css"
import "vue-pdf-embed/dist/style/textLayer.css"
import { ArrowLeft } from "@element-plus/icons-vue";

// either URL, Base64, binary, or document proxy
const pdfSource = "http://127.0.0.1:9000/test/上机考场位置示意图.pdf"
onMounted(() => {})
// export const state =reactive({
//   source:"http://127.0.0.1:9000/admin/南京农业大学本科生毕业论文（设计）撰写规范（试行）.pdf",
//   pageNum:1,
//   scale:1,
//   numPages:0,
//   isloading:true,
//   showAllPages: true,
// })
const totalPage = ref < Number > 0
const handleDocumentLoad = ({ numPages }) => {
  state.numPages = numPages
}
const handleDocumentRender = () => {
  state.isloading = false
  // totalPage.value=state.numPages;
  console.log(state)
  // console.log(totalPage)
}
</script>

<template>
  <div class="app-container">
    <template v-if="state.isloading"> Loading... </template>
    <template v-else>
      <div>
        <span v-if="showAllPages"> {{ state.numPages }} page(s) </span>
        <span v-else>
          <!-- <el-button type="primary" :icon="ArrowLeft">Previous Page</el-button> -->
          <el-button type="primary" :icon="ArrowLeft" :disabled="state.pageNum <= 1" @click="state.pageNum--">❮上一页</el-button>

          {{ state.pageNum }} / {{ state.numPages }}

          <el-button type="primary" :disabled="state.pageNum >= state.numPages" @click="state.pageNum++">下一页❯</el-button>
        </span>
      </div>
    </template>
    <VuePdfEmbed
      annotation-layer
      text-layer
      :source="state.source"
      :scale="state.scale"
      :page="state.pageNum" @loaded="handleDocumentLoad"
      @rendered="handleDocumentRender"
    />
    <!-- <iframe src="src\views\system-notice\notice\pdf.html" frameborder="0" width="100%" height="500px" /> -->
  </div>
</template>
<style></style>
