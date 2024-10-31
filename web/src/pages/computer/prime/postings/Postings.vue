
<template>

  <div class="ss">
    <div class="top">
      <div>
        <span>用户名称：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
      </div>
      <div>
        <span>发布地区：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入发布地区" button/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="set">
      <a-button status="danger">批量删除</a-button>
      <a-button type="primary">设为精华帖</a-button>
      <a-button type="primary">设为置顶</a-button>
    </div>

    <div class="wrapper">
      <a-table :data="pagesData" @page-change="handleChangePage" :bordered="{cell:true}" :row-selection="rowSelection">
        <template #columns>
          <a-table-column title="id" data-index="id"></a-table-column>
          <a-table-column title="标题" data-index="title"></a-table-column>
          <a-table-column title="评论数" data-index="common_num"></a-table-column>
          <a-table-column title="点赞数" data-index="thumbs_up_num"></a-table-column>
          <a-table-column title="创建时间" data-index="create_time"></a-table-column>
          <a-table-column title="话题" data-index=""></a-table-column>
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
import {getCurrentInstance, onMounted, reactive, ref} from "vue";
import {appPagesListAPI, userInfoListApi} from "@/api/system.js";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

// const {proxy}=getCurrentInstance();
// const status=reactive({
//   current:0,
//   size:10
// })
// const handleChangePage=(current)=>{
//   status.current=current;
//   appPagesListAPI(status).then((res)=>{
//     pagesData.value=res.data.records
//   })
// }
// const pagesData=ref([])
// onMounted(()=>{
//   appPagesListAPI(status).then((res)=>{
//     pagesData.value=res.data.records
//   })
// })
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