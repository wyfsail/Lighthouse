
<template>
  <div class="form">
    <a-table :bordered="{cell:true}" :row-selection="rowSelection">
      <template #columns>
        <a-table-column title="序号" data-index="id"></a-table-column>
        <a-table-column title="标题" data-index="title"></a-table-column>
        <a-table-column title="类型" data-index=""></a-table-column>
        <a-table-column title="内容" data-index=""></a-table-column>
        <a-table-column title="创建者" data-index=""></a-table-column>
        <a-table-column title="创建时间" data-index="create_time"></a-table-column>
        <a-table-column title="操作" data-index="optional" width="200">
          <template #cell="{record}" class="option">
            <a-button type="primary">查看</a-button>

            <a-button status="danger" @click="delClick">删除</a-button>
            <a-modal v-model:visible="del" @ok="delOk" @cancel="delCancel">
              <template #title>
                提醒
              </template>
              <div>是否确认删除</div>
            </a-modal>
          </template>
        </a-table-column>
      </template>
    </a-table>
  </div>
</template>

<script setup>
import {reactive,ref} from "vue";

/*表格数据选择*/
const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

/*删除操作*/
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = () => {
  del.value = false;
};
const delCancel = () => {
  del.value = false;
}
</script>

<style scoped>
.form {
  margin-top: 3vh;
  button {
    margin-left: 15px;
  }
}
</style>