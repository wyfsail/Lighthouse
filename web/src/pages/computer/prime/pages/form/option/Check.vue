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
  title:'',
  content:'',
})


</script>

<template>
  <a-button type="primary" @click="handleClick">查看</a-button>
  <a-modal v-model:visible="revise" @cancel="handleCancel" @ok="handleOk" >
    <template #title>
      帖子内容
    </template>
    <a-form :model="form" :style="{ width: '400px' }">
      <a-form-item field="title" label="帖子标题">
        <a-input placeholder="帖子标题"/>
      </a-form-item>

      <a-form-item field="content" label="帖子内容">
        <a-textarea :style="{height: '100px'}" placeholder="请输入内容..." disabled show-word-limit/>
      </a-form-item>

    </a-form>
  </a-modal>
</template>

<style scoped>
button {
  margin-left: 15px;
}
</style>