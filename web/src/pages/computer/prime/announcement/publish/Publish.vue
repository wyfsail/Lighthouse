<!--发布公告表单-->

<template>

  <a-form :model="form" :style="{ width: '400px' }">
    <a-form-item field="title" label="公告标题">
      <a-input placeholder="请输入标题..."/>
    </a-form-item>

    <a-form-item field="type" label="类型">
      <a-select allow-clear placeholder="请选择类型">
        <a-option>公告</a-option>
        <a-option>通知</a-option>
      </a-select>
    </a-form-item>

    <a-form-item field="post" label="Post">
      <a-textarea :style="{height: '100px'}" placeholder="请输入内容..." :max-length="80" allow-clear show-word-limit/>
    </a-form-item>
  </a-form>


</template>

<script setup>

import {reactive} from "vue";

const form = reactive({
  title: '',
  type: '',
  post: '',
})


</script>


<style scoped>

</style>