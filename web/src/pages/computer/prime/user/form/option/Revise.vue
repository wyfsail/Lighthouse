<script setup>
import {ref, reactive, onMounted} from "vue";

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
  phone:'',
  email:'',
  address:'',
  area:'',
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
      <a-form-item field="nickname" label="姓名">
        <a-input placeholder="姓名"/>
      </a-form-item>

      <a-form-item field="username" label="账号">
        <a-input placeholder="账号"/>
      </a-form-item>

      <a-form-item field="phone" label="手机号">
        <a-input placeholder="手机号"/>
      </a-form-item>

      <a-form-item field="email" label="邮箱">
        <a-input placeholder="邮箱"/>
      </a-form-item>

      <a-form-item field="address" label="地址">
        <a-input placeholder="地址"/>
      </a-form-item>

      <a-form-item field="area" label="地区">
        <a-input placeholder="地区"/>
      </a-form-item>

      <a-form-item field="role" label="角色">
        <a-select allow-clear placeholder="请选择角色">
          <a-option>管理员</a-option>
          <a-option>用户</a-option>
        </a-select>
      </a-form-item>

      <a-form-item field="type" label="用户类型">
        <a-select allow-clear placeholder="请选择类型">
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