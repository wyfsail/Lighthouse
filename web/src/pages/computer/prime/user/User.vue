<template>
  <div class="users">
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

    <div class="wrapper">
      <a-table :data="tableData" :bordered="{cell:true}" @page-change="handleChangePage" :row-selection="rowSelection">
        <template #columns>
          <a-table-column title="姓名" data-index="nickname"></a-table-column>
          <a-table-column title="账号" data-index="username"></a-table-column>
          <a-table-column title="手机号" data-index="phone"></a-table-column>
          <a-table-column title="邮箱" data-index="email"></a-table-column>
          <a-table-column title="地址" data-index="address"></a-table-column>
          <a-table-column title="地区" data-index="area"></a-table-column>
          <a-table-column title="角色" data-index="role"></a-table-column>
          <a-table-column title="用户类型" data-index="type"></a-table-column>
          <a-table-column title="操作" data-index="optional" width="200">
            <template #cell="{record}" class="option">
              <a-button type="primary" @click="$modal.info({title:'Name',content:record.name })">修改</a-button>
              <a-button status="danger" @click="$modal.info({title:'删除'})">删除</a-button>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>

</template>


<script setup>
import {ref,onMounted,reactive,getCurrentInstance} from "vue"

import {userInfoListApi} from "@/api/system.js";

//上下文
const {proxy}=getCurrentInstance();
//分页器状态
const status=reactive({
  current:0,
  size:10
})
const handleChangePage=(current)=>{
  status.current=current;
  userInfoListApi(status).then((res)=>{
    tableData.value=res.data.records
  })
}
//表格数据
const tableData=ref([])
onMounted(()=>{
  userInfoListApi(status).then((res)=>{
    tableData.value=res.data.records
  })
})

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});
</script>

<style scoped>
.users {
  margin: 30px;
}

span {
  color: black;
}

.top {
  display: flex;
  align-items: center;

  button {
    margin-left: 30px;
  }
}

.top > div {
  margin-left: 40px;
}

.wrapper {
  margin-top: 50px;

  button {
    margin-left: 15px;
  }
}

</style>