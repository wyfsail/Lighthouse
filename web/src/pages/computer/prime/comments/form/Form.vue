<script setup>
import {reactive,ref,getCurrentInstance, onMounted} from "vue";
import Delete from "@/pages/computer/prime/comments/option/Delete.vue";
import Check from "@/pages/computer/prime/comments/option/Check.vue";
import {commentsInfoListApi} from "@/api/common.js";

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
  commentsInfoListApi(status).then((res)=>{
    commentsData.value=res.data.records
  })
}
//表格数据
const commentsData=ref([])
onMounted(()=>{
  commentsInfoListApi(status).then((res)=>{
    commentsData.value=res.data.records
  })
})
</script>

<template>
  <div class="form">
    <a-table :data="commentsData" :bordered="{cell:true}" :row-selection="rowSelection" @page-change="handleChangePage">
      <template #columns>
        <a-table-column title="ID" data-index="page_id" width="100"></a-table-column>
        <a-table-column title="回复对象" data-index="for_user" width="150"></a-table-column>
        <a-table-column title="内容" data-index="content"></a-table-column>
        <a-table-column title="点赞量" data-index="thumbs_up" :sortable="sortable" width="100"></a-table-column>
        <a-table-column title="评论时间" data-index="create_time" :sortable="sortable" width="200"></a-table-column>
        <a-table-column title="操作" data-index="optional" width="200">
          <template #cell="{record}" class="option">
            <Check></Check>
            <Delete></Delete>
          </template>
        </a-table-column>
      </template>
    </a-table>
  </div>

</template>

<style scoped>
.form {
  margin-top: 3vh;
  button {
    margin-left: 15px;
  }

}
</style>