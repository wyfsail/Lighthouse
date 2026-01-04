<script setup>
import {reactive, ref, onMounted, getCurrentInstance} from "vue";
import {getRoleListAPI, getTypeListAPI, updateUserRoleApi, updateUserTypeApi, userInfoListApi, deleteUserAPI} from "@/api/computer/system.js";
import {Message} from '@arco-design/web-vue';

//上下文
const {proxy} = getCurrentInstance();
//分页器状态
const status = reactive({
  current: 1,  // 修复：从1开始，不是0
  size: 10
})
//表格数据
const tableData = ref([])
const totalRecords = ref(0);  // 用于保存总记录数
const handleChangePage = (current) => {
  status.current = current;
  userInfoListApi(status).then((res) => {
    if (res.code === 200 && res.data) {
      tableData.value = res.data.records || [];
      totalRecords.value = res.data.total || 0;
    }
  }).catch((err) => {
    console.error('分页查询错误:', err);
    Message.error('获取数据失败');
  })
}

//用户角色数据
const roleList = ref()
const typeList = ref()
const loading = ref(true);
onMounted(() => {
  userInfoListApi(status).then((res) => {
    if (res.code === 200 && res.data) {
      tableData.value = res.data.records || [];
      totalRecords.value = res.data.total || 0;
    } else {
      tableData.value = [];
      totalRecords.value = 0;
      Message.error('获取用户列表失败');
    }
    loading.value = false;
  }).catch((err) => {
    console.error('获取用户列表错误:', err);
    tableData.value = [];
    totalRecords.value = 0;
    loading.value = false;
    Message.error('获取用户列表失败，请检查后端服务');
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
const delOk = (record) => {
  deleteUserAPI({uid: record.uid}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
      // 刷新列表
      userInfoListApi(status).then((res) => {
        if (res.code === 200 && res.data) {
          tableData.value = res.data.records || [];
          totalRecords.value = res.data.total || 0;
        }
      })
    } else {
      Message.error(res.msg)
    }
  })
};


</script>

<template>
  <div class="user">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入用户姓名">
          <template #prefix>
            <icon-user/>
          </template>
        </a-input>
      </div>

      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入账号">
          <template #prefix>
            <icon-search/>
          </template>
        </a-input>
      </div>
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入电话号码">
          <template #prefix>
            <icon-phone/>
          </template>
        </a-input>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" :bordered="false" :data="tableData"
               :pagination="{total: totalRecords,showJumper: true}"
               :size="'small'"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" title="姓名">
            <template #cell="{ record }">
              <span>{{ record.nickName || record.userName }}</span>
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="userName" title="账号"></a-table-column>
          <a-table-column align="center" data-index="phone" title="手机号"></a-table-column>
          <a-table-column align="center" data-index="email" title="邮箱"></a-table-column>
          <a-table-column align="center" data-index="address" title="地址"></a-table-column>
          <a-table-column align="center" data-index="area" title="地区"></a-table-column>
          <a-table-column #cell="{record}" align="center" data-index="role" title="角色">
            <a-select v-model="record.role" @change="(newRoleId)=>reviseRole(newRoleId, record)">
              <a-option v-for="(item,index) in roleList" :key="index" :label="item.role" :value="item.id"></a-option>
            </a-select>
          </a-table-column>
          <a-table-column #cell="{record}" align="center" data-index="type" title="用户类型">
            <a-select v-model="record.type" @change="(newTypeId)=>reviseType(newTypeId, record)">
              <a-option v-for="(item,index) in typeList" :key="index" :label="item.name" :value="item.id"></a-option>
            </a-select>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                <a-button class="delete-button" status="danger" type="text">
                  <template #icon>
                    <icon-delete/>
                  </template>
                  删除
                </a-button>
              </a-popconfirm>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>
</template>

<style scoped>

.form {
  margin: 20px;

}

.top {
  display: flex;
  align-items: center;
  margin-left: 10px;

  div {
    margin-top: 30px;
    margin-left: 10px;
  }

  button {
    margin-left: 10px;
  }
}

.delete-button {
  color: rgb(var(--danger-6));

  &:hover {
    background-color: rgb(var(--danger-1));
    color: rgb(var(--danger-7));
  }
}

</style>