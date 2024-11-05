
<template>
  <div class="form">
    <a-table :data="pageData" :bordered="{cell:true}" :row-selection="rowSelection" @page-change="handleChangePage">
      <template #columns>
        <a-table-column title="id" data-index="id" width="100"></a-table-column>
        <a-table-column title="话题" data-index="topic"></a-table-column>
        <a-table-column title="标题" data-index="title"></a-table-column>
        <a-table-column title="评论数" data-index="common_num" :sortable="sortable" width="100"></a-table-column>
        <a-table-column title="点赞数" data-index="thumbs_up_num" :sortable="sortable" width="100"></a-table-column>
        <a-table-column title="创建时间" data-index="create_time" :sortable="sortable" width="200"></a-table-column>
        <a-table-column title="评论地区" data-index="type" width="150"></a-table-column>
        <a-table-column title="操作" data-index="optional" width="200" min-width="100">
          <template #cell="{record}" class="option">
            <Check></Check>
            <Delete></Delete>
          </template>
        </a-table-column>
      </template>
    </a-table>
  </div>
</template>

<script setup>
import {getCurrentInstance, onMounted, reactive,ref} from "vue";
import Delete from "@/pages/computer/prime/pages/form/option/Delete.vue";
import Check from "@/pages/computer/prime/pages/form/option/Check.vue";
import {pagesInfoListApi} from "@/api/page.js";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

const sortable = reactive({
  sortDirections: ['ascend', 'descend']
})

//上下文
const {proxy}=getCurrentInstance();
//分页器状态
const status=reactive({
  current:0,
  size:10
})
const handleChangePage=(current)=>{
  status.current=current;
  pagesInfoListApi(status).then((res)=>{
    pageData.value=res.data.records
  })
}
//表格数据
const pageData=ref([])
onMounted(()=>{
  pagesInfoListApi(status).then((res)=>{
    pageData.value=res.data.records
  })
})
</script>

<style scoped>

.form {
  margin-top: 3vh;
  button {
    margin-left: 15px;
  }
}
</style>