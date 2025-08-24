import { onMounted,ref,reactive,watch } from "vue"
export const state =reactive({
    source:"http://127.0.0.1:9000/admin/南京农业大学本科生毕业论文（设计）撰写规范（试行）.pdf",
    pageNum:1,
    scale:1,
    numPages:0,
    isloading:true,
    showAllPages: true,
  })