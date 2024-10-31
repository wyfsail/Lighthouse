<script setup>
import {Textarea} from "@arco-design/web-vue";
import {addPageApi} from "@/api/appPages.js";
const handleAddPage=()=>{
  addPageApi({}).then(res=>{

  })
}
</script>

<template>
<div class="editor-container">
  <div class="input-container">
    <input class="title-input" placeholder="请输入标题">
    <Textarea class="content-input arco-textarea-focus" :auto-size="{minRows:5,maxRows:15}" placeholder="请输入内容" :max-length="256" show-word-limit ></Textarea>
    <input class="type-input" placeholder="请输入分类">
  </div>
</div>
</template>

<style scoped lang="scss">
.editor-container {
  padding:10px;
  .input-container{
    width: calc(100% - 20px);
    min-height: 180px;
    border-radius: 10px;
    background: #ffffff;
    padding: 10px 10px 0 10px;
    .title-input{
      width: 100%;
      border: none;
      margin-bottom: 10px;
      height: 30px;
      outline: none;
    }
    .content-input{
      width: 100%;
      border: none;
      outline: none;
      padding-bottom:20px;
      margin-bottom: 10px;
      :deep(.arco-textarea){
        padding:0 2px;
      }
    }
    .type-input{
      width: 100%;
      border: none;
      margin-bottom: 10px;
      height: 30px;
      outline: none;
    }
  }
}
</style>