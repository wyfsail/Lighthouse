<script setup>
import {reactive} from "vue";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});
</script>

<template>
  <div class="form">
    <a-table :bordered="{cell:true}" :row-selection="rowSelection">
      <template #columns>
        <a-table-column title="姓名" data-index="nickname"></a-table-column>
        <a-table-column title="评论时间" data-index="time"></a-table-column>
        <a-table-column title="评论地区" data-index="area"></a-table-column>
        <a-table-column title="敏感词" data-index=""></a-table-column>
        <a-table-column title="点赞量" data-index=""></a-table-column>
        <a-table-column title="操作" data-index="optional" width="200">
          <template #cell="{record}" class="option">
            <a-button type="primary">查看</a-button>
            <a-button status="danger">删除</a-button>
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