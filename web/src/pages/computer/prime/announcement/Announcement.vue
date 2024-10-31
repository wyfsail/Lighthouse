
<template>

  <div class="ss">
    <div class="top">
      <div>
        <span>标题：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入标题" button/>
      </div>
      <div>
        <span>操作人员：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入名字" button/>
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

    <div class="set">
      <a-button type="primary">发布</a-button>
    </div>

    <div class="wrapper">
      <a-table :bordered="{cell:true}" :row-selection="rowSelection">
        <template #columns>
          <a-table-column title="序号" data-index="id"></a-table-column>
          <a-table-column title="公告标题" data-index="title"></a-table-column>
          <a-table-column title="公告类型" data-index=""></a-table-column>
          <a-table-column title="创建者" data-index=""></a-table-column>
          <a-table-column title="创建时间" data-index="create_time"></a-table-column>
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
  div{margin-left: 40px}
  button {
    margin-left: 30px;
  }
}
.set{
  margin-right: 70vw;
  margin-top: 5vh;
}
.wrapper {
  margin-top: 3vh;
  button {
    margin-left: 15px;
  }
}
</style>