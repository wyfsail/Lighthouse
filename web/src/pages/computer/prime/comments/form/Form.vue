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
        <a-table-column title="姓名" data-index="nickname"></a-table-column>
        <a-table-column title="评论时间" data-index="time" :sortable="sortable"></a-table-column>
        <a-table-column title="评论地区" data-index="area"></a-table-column>
        <a-table-column title="敏感词" data-index=""></a-table-column>
        <a-table-column title="点赞量" data-index="" :sortable="sortable"></a-table-column>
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