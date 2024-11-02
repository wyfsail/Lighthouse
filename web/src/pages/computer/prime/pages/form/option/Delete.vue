<script setup>
import {ref} from "vue";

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

<template>
  <a-button status="danger" @click="delClick">删除</a-button>
  <a-modal v-model:visible="del" @ok="delOk" @cancel="delCancel">
    <template #title>
      提醒
    </template>
    <div>此操作不可逆</div>
    <div>是否确认删除</div>
  </a-modal>
</template>

<style scoped>
button {
  margin-left: 15px;
}
div{
  display: flex;
  justify-content: center;
  font-size: 20px;
}
</style>