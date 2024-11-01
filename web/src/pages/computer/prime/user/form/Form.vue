<script setup>
import {reactive,ref,onMounted,getCurrentInstance} from "vue";
import {userInfoListApi} from "@/api/system.js";
import Revise from "@/pages/computer/prime/user/form/option/Revise.vue";
import Delete from "@/pages/computer/prime/user/form/option/Delete.vue";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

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


</script>

<template>
  <div class="form">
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
            <Revise></Revise>
            <Delete></Delete>
          </template>
        </a-table-column>
      </template>
    </a-table>
  </div>
</template>

<style scoped>
.form {
  margin-top: 50px;
}
</style>