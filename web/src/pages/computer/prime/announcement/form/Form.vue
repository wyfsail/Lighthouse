<template>
  <div class="form">
    <a-table :bordered="{cell:true}" :row-selection="rowSelection">
      <template #columns>
        <a-table-column align="center" data-index="id" title="序号"></a-table-column>
        <a-table-column align="center" data-index="title" title="标题"></a-table-column>
        <a-table-column align="center" data-index="" title="类型"></a-table-column>
        <a-table-column align="center" data-index="" title="内容"></a-table-column>
        <a-table-column align="center" data-index="" title="创建者"></a-table-column>
        <a-table-column align="center" data-index="create_time" title="创建时间"></a-table-column>
        <a-table-column align="center" data-index="optional" title="操作" width="200">
          <template #cell="{record}" class="option">
            <a-space>
              <a-button type="primary">查看</a-button>
              <a-button status="danger" @click="delClick">删除</a-button>
            </a-space>
          </template>
        </a-table-column>
      </template>
    </a-table>

    <a-modal v-model:visible="del" @cancel="delCancel" @ok="delOk">
      <template #title>
        提醒
      </template>
      <div>是否确认删除</div>
    </a-modal>
  </div>
</template>

<script setup>
import {reactive, ref} from "vue";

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
}
</style>