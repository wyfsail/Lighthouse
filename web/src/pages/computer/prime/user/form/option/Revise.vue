<script setup>
import {ref, reactive, onMounted} from "vue";
import {userInfoListApi} from "@/api/system.js";

const revise = ref(false);
const handleClick = () => {
  revise.value = true;
};
const handleOk = () => {
  revise.value = false;
};
const handleCancel = () => {
  revise.value = false;
}

const form = reactive({
  nickname:'',
  username:'',
  role:'',
  type: '',
})

</script>

<template>
  <a-button type="primary" @click="handleClick">修改</a-button>
  <a-modal v-model:visible="revise" @cancel="handleCancel" @ok="handleOk" >
    <template #title>
      修改信息
    </template>
    <a-form :model="form" :style="{ width: '400px' }">

      <a-table-column title="姓名" data-index="nickname" disabled></a-table-column>
      <a-table-column title="账号" data-index="username" disabled></a-table-column>

      <a-form-item field="role" label="角色">
        <a-select allow-clear placeholder="role">
          <a-option>管理员</a-option>
          <a-option>用户</a-option>
        </a-select>
      </a-form-item>

      <a-form-item field="type" label="用户类型">
        <a-select allow-clear placeholder="type">
          <a-option>学生</a-option>
          <a-option>老师</a-option>
          <a-option>家长</a-option>
        </a-select>
      </a-form-item>

    </a-form>
  </a-modal>
</template>

<style scoped>
button {
  margin-left: 15px;
}
</style>