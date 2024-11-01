<script setup>

</script>

<template>
  <div class="top">
    <div>
      <span>标题：</span>
      <a-input :style="{width:'200px'}" button placeholder="请输入标题"/>
    </div>
    <div>
      <span>操作人员：</span>
      <a-input :style="{width:'200px'}" button placeholder="请输入名字"/>
    </div>
    <div>
      <span>公告类型：</span>
      <a-select :style="{width:'200px'}" placeholder="Please select ...">
        <a-option>公告</a-option>
        <a-option>通知</a-option>
      </a-select>
    </div>
    <div>
      <a-button type="primary">搜索</a-button>
      <a-button>重置</a-button>
    </div>
  </div>
</template>

<style scoped>

button {
  margin-left: 30px;
}
.top {
  display: flex;
  align-items: center;
  div {
    margin-left: 40px
  }
}
span {
  color: black;
}

</style>