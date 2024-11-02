<script setup>
import {reactive} from "vue";
import Delete from "@/pages/computer/prime/comments/option/Delete.vue";
import Check from "@/pages/computer/prime/comments/option/Check.vue";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

const sortable = reactive({
    sortDirections: ['ascend', 'descend']
})
</script>

<template>
  <div class="form">
    <a-table :bordered="{cell:true}" :row-selection="rowSelection">
      <template #columns>
        <a-table-column title="ID" data-index="page_id" width="100"></a-table-column>
        <a-table-column title="姓名" data-index="nickname" width="150"></a-table-column>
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