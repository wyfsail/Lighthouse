<script setup>
import {reactive,ref,onMounted,getCurrentInstance} from "vue";
import {updateUserRoleApi, updateUserTypeApi, userInfoListApi} from "@/api/system.js";
import { Message } from '@arco-design/web-vue';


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

const form = reactive({
  nickname:'',
  username:'',
  userId:'',
  role:'',
  type: '',
})
//修改操作
const revise = ref(false);
const handleClick = (user) => {
  form.nickname = user.nickname;
  form.username = user.username;
  form.userId = user.uid;
  form.role = user.role;
  form.type = user.type;
  revise.value = true;
  revise.value = true;
};
const handleOk = async () => {
  try {
    const {userId,role,type} = form;
    console.log("表单数据：", form);
    //根据表单内容调用API
    const apiPromises=[];
    if(role){
      apiPromises.push(updateUserRoleApi({userId,roleId:role}));
      console.log("正在更新角色...");
    }
    if (type){
      apiPromises.push(updateUserTypeApi({userId,typeId:type}));
      console.log("正在更新类型...");
    }
    //并行执行API调用
    const responses = await Promise.all(apiPromises);
    console.log("API 响应：", responses);

    //更新数据
    await userInfoListApi({current:1,size:10}).then((res)=>{
      tableData.value=res.data.records;
    })
    revise.value = false;
  }
  catch (error) {
    console.error("更新失败:", error);
  }
};

const handleCancel = () => {
  revise.value = false;
}

// 删除操作
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = () => {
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
            <a-button type="primary" @click="handleClick(record)">修改</a-button>
            <a-button status="danger" @click="delClick">删除</a-button>
          </template>
        </a-table-column>
      </template>
    </a-table>
  </div>

<!--修改操作-->
  <a-modal v-model:visible="revise" @cancel="handleCancel" @ok="handleOk" >
    <template #title>
      修改信息
    </template>
    <a-form :model="form" :style="{ width: '400px' }">

      <a-form-item field="nickname" label="姓名" disabled>
        <a-input v-model="form.nickname" placeholder="nickname"/>
      </a-form-item>
      <a-form-item field="username" label="账号" disabled>
        <a-input v-model="form.username" placeholder="username"/>
      </a-form-item>

      <a-form-item field="role" label="角色">
        <a-select v-model="form.role" allow-clear placeholder="role">
          <a-option>管理员</a-option>
          <a-option>用户</a-option>
        </a-select>
      </a-form-item>

      <a-form-item field="type" label="用户类型">
        <a-select v-model="form.type" allow-clear placeholder="type">
          <a-option>学生</a-option>
          <a-option>老师</a-option>
          <a-option>家长</a-option>
        </a-select>
      </a-form-item>

    </a-form>
    {{form}}
  </a-modal>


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
    margin-left: 15px;
  }
}
</style>