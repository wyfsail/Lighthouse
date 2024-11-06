<script setup>
import {reactive,ref,onMounted,getCurrentInstance} from "vue";
import {getRoleListAPI, getTypeListAPI, updateUserRoleApi, updateUserTypeApi, userInfoListApi} from "@/api/system.js";
import { Message } from '@arco-design/web-vue';

//上下文
const {proxy}=getCurrentInstance();
//分页器状态
const status=reactive({
  current:0,
  size:10
})
//表格数据
const tableData=ref([])
const handleChangePage=(current)=>{
  status.current=current;
  userInfoListApi(status).then((res)=>{
    tableData.value=res.data.records
  })
}

//用户角色数据
const roleList=ref()
const typeList=ref()
onMounted(()=>{
  userInfoListApi(status).then((res)=>{
    tableData.value=res.data.records
  })
  getRoleListAPI().then((res)=>{
    roleList.value=res.data
  })
  getTypeListAPI().then((res)=>{
    typeList.value=res.data
  })
})

//修改操作
const reviseRole = async (newRoleId,record)=>{
  updateUserRoleApi({ userId: record.uid, roleId: newRoleId }).then((res)=>{
    if (res.code===200){
      Message.success(res.msg)
    }else{
      Message.error(res.msg)
    }
  })


}

const reviseType = async (newTypeId,record)=>{
  updateUserTypeApi({ userId: record.uid, typeId: newTypeId }).then((res)=>{

    if (res.code===200){
      Message.success(res.msg)
    }else{
      Message.error(res.msg)
    }
  })


}

// 删除操作
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = () => {
  Message.success({
    content:'用户信息已删除',
    position:"top",
  })
  del.value = false;
};
const delCancel = () => {
  del.value = false;
}

</script>

<template>
  <div class="form">
    <a-table :data="tableData" :bordered="{cell:true}" @page-change="handleChangePage">
      <template #columns>
        <a-table-column title="姓名" data-index="nickname" width="80" align="center"></a-table-column>
        <a-table-column title="账号" data-index="username" width="100" align="center"></a-table-column>
        <a-table-column title="手机号" data-index="phone" align="center"></a-table-column>
        <a-table-column title="邮箱" data-index="email" align="center"></a-table-column>
        <a-table-column title="地址" data-index="address" width="200" align="center"></a-table-column>
        <a-table-column title="地区" data-index="area" width="150" align="center"></a-table-column>
        <a-table-column title="角色" data-index="role" #cell="{record}" width="130" align="center">
          <a-select v-model="record.role" placeholder="role" @change="(newRoleId)=>reviseRole(newRoleId, record)">
            <a-option v-for="(item,index) in roleList" :key="index" :label="item.role" :value="item.id"></a-option>
          </a-select>
        </a-table-column>
        <a-table-column title="用户类型" data-index="type" #cell="{record}" width="120" align="center">
          <a-select v-model="record.type" placeholder="type" @change="(newTypeId)=>reviseType(newTypeId, record)">
            <a-option v-for="(item,index) in typeList" :key="index" :label="item.name" :value="item.id"></a-option>
          </a-select>
        </a-table-column>
        <a-table-column title="操作" data-index="optional" width="100" align="center">
          <template #cell="{record}" class="option">
            <a-button status="danger" @click="delClick">删除</a-button>
          </template>
        </a-table-column>
      </template>
    </a-table>
  </div>

<!--删除操作-->
  <a-modal v-model:visible="del" @ok="delOk" @cancel="delCancel">
    <template #title>
      提醒
    </template>
    <div>此操作不可逆</div>
    <div>是否确认删除</div>
  </a-modal>


</template>

<style scoped>
.form {
  margin-top: 50px;
  button {
    align-content: center;
  }
}
</style>