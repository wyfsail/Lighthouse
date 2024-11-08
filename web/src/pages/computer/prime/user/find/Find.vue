<script setup>



</script>

<template>
  <div class="top">
    <div>
      <span>用户名称：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
    </div>

    <div>
      <span>账号：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
    </div>
    <div>
      <span>手机号码：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
    </div>
    <div>
      <a-button type="primary">搜索</a-button>
      <a-button>重置</a-button>
    </div>
  </div>
</template>

<style scoped>
span {
  color: black;
}

.top {
  display: flex;
  align-items: center;
  div {
    margin-left: 30px;
  }
  button {
    margin-left: 10px;
  }
}
</style>