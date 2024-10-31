
<template>

  <div class="ss">
    <div class="top">
      <div>
        <span>用户名称：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
      </div>
      <div>
        <span>评论地区：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入评论地区" button/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="set">
      <a-button status="danger">批量删除</a-button>
      <a-button type="primary">设为神评</a-button>
      <a-button type="primary">设为置顶</a-button>
    </div>

    <div class="wrapper">
      <a-table :bordered="{cell:true}" :row-selection="rowSelection">
        <template #columns>
          <a-table-column title="姓名" data-index="nickname"></a-table-column>
          <a-table-column title="评论时间" data-index="time"></a-table-column>
          <a-table-column title="评论地区" data-index="area"></a-table-column>
          <a-table-column title="敏感词" data-index=""></a-table-column>
          <a-table-column title="点赞量" data-index=""></a-table-column>
          <a-table-column title="操作" data-index="optional" width="200">
            <template #cell="{record}" class="option">
              <a-button type="primary">查看</a-button>
              <a-button status="danger">删除</a-button>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>

</template>

<script setup>
import {useRowSelection} from "@arco-design/web-vue/es/table/hooks/use-row-selection.js";
import {reactive} from "vue";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});
</script>

<style scoped>
.ss{
  margin: 30px;
}
span {
  color: black;
}
.top {
  display: flex;
  align-items: center;
  div{
    margin-left: 40px;
  }
  button {
    margin-left: 30px;
  }
}
.set{
  margin-right: 57vw;
  margin-top: 5vh;
  button{
    margin-left: 20px;
  }
}
.wrapper {
  margin-top: 3vh;
  button {
    margin-left: 15px;
  }
}
</style>