<script setup>
import {reactive, ref, onMounted, getCurrentInstance} from "vue";
import {getRoleListAPI, getTypeListAPI, updateUserRoleApi, updateUserTypeApi, userInfoListApi} from "@/api/system.js";
import {Message} from '@arco-design/web-vue';

//上下文
const {proxy} = getCurrentInstance();
//分页器状态
const status = reactive({
  current: 0,
  size: 10
})
//表格数据
const tableData = ref([])
const totalRecords = ref(0);  // 用于保存总记录数
const handleChangePage = (current) => {
  status.current = current;
  userInfoListApi(status).then((res) => {
    tableData.value = res.data.records;
    totalRecords.value = res.data.total;
  })
}

//用户角色数据
const roleList = ref()
const typeList = ref()
const loading = ref(true);
onMounted(() => {
  userInfoListApi(status).then((res) => {
    tableData.value = res.data.records;
    totalRecords.value = res.data.total;
    loading.value = false;
  })
  getRoleListAPI().then((res) => {
    roleList.value = res.data
  })
  getTypeListAPI().then((res) => {
    typeList.value = res.data
  })
})

//修改操作
const reviseRole = async (newRoleId, record) => {
  updateUserRoleApi({userId: record.uid, roleId: newRoleId}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
    } else {
      Message.error(res.msg)
    }
  })
}
const reviseType = async (newTypeId, record) => {
  updateUserTypeApi({userId: record.uid, typeId: newTypeId}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
    } else {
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

  del.value = false;
};


</script>

<template>
  <div class="user">
    <div class="top">
      <div>
        <span>用户名称：</span>
        <a-input :style="{width:'200px'}" button placeholder="请输入用户名称"/>
      </div>

      <div>
        <span>账号：</span>
        <a-input :style="{width:'200px'}" button placeholder="请输入用户名称"/>
      </div>
      <div>
        <span>手机号码：</span>
        <a-input :style="{width:'200px'}" button placeholder="请输入用户名称"/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" :bordered="{cell:true}" :data="tableData"
               :size="'small'"
               @page-change="handleChangePage"
               :pagination="{total: totalRecords,showJumper: true}">
        <template #columns>
          <a-table-column align="center" data-index="nickname" title="姓名" :width="80"></a-table-column>
          <a-table-column align="center" data-index="username" title="账号" :width="100"></a-table-column>
          <a-table-column align="center" data-index="phone" title="手机号"></a-table-column>
          <a-table-column align="center" data-index="email" title="邮箱"></a-table-column>
          <a-table-column align="center" data-index="address" title="地址" :width="200"></a-table-column>
          <a-table-column align="center" data-index="area" title="地区" :width="150"></a-table-column>
          <a-table-column #cell="{record}" align="center" data-index="role" title="角色" :width="130">
            <a-select v-model="record.role" @change="(newRoleId)=>reviseRole(newRoleId, record)">
              <a-option v-for="(item,index) in roleList" :key="index" :label="item.role" :value="item.id"></a-option>
            </a-select>
          </a-table-column>
          <a-table-column #cell="{record}" align="center" data-index="type" title="用户类型" :width="120">
            <a-select v-model="record.type" @change="(newTypeId)=>reviseType(newTypeId, record)">
              <a-option v-for="(item,index) in typeList" :key="index" :label="item.name" :value="item.id"></a-option>
            </a-select>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作" :width="100">
            <template #cell="{record}" class="option">
              <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning">
                <a-button status="danger" @click="delClick" @ok="delOk">删除</a-button>
              </a-popconfirm>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>
</template>

<style scoped>
.user {
  margin: 30px;
}

.form {
  margin-top: 5vh;
}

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