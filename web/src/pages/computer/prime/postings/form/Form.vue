
<template>
  <div class="form">
    <a-table :bordered="{cell:true}" :row-selection="rowSelection">
      <template #columns>
        <a-table-column title="id" data-index="id"></a-table-column>
        <a-table-column title="话题" data-index=""></a-table-column>
        <a-table-column title="标题" data-index="title"></a-table-column>
        <a-table-column title="评论数" data-index="common_num" :sortable="sortable"></a-table-column>
        <a-table-column title="点赞数" data-index="thumbs_up_num" :sortable="sortable"></a-table-column>
        <a-table-column title="创建时间" data-index="create_time" :sortable="sortable"></a-table-column>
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

<script setup>
import {reactive} from "vue";
import Delete from "@/pages/computer/prime/postings/form/option/Delete.vue";
import Check from "@/pages/computer/prime/postings/form/option/Check.vue";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

const sortable = reactive({
  sortDirections: ['ascend', 'descend']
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