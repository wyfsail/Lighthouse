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
  <div class="user-page">
    <div class="search-card">
      <div class="search-title">用户筛选</div>
      <div class="search-content">
        <div class="search-item">
          <a-input :style="{width:'220px'}" placeholder="请输入用户姓名">
            <template #prefix>
              <icon-user/>
            </template>
          </a-input>
        </div>

        <div class="search-item">
          <a-input :style="{width:'220px'}" placeholder="请输入账号">
            <template #prefix>
              <icon-search/>
            </template>
          </a-input>
        </div>
        
        <div class="search-item">
          <a-input :style="{width:'220px'}" placeholder="请输入电话号码">
            <template #prefix>
              <icon-phone/>
            </template>
          </a-input>
        </div>
        
        <div class="search-actions">
          <a-button type="primary" class="search-btn">
            <template #icon>
              <icon-search/>
            </template>
            搜索
          </a-button>
          <a-button class="reset-btn">
            重置
          </a-button>
        </div>
      </div>
    </div>

    <div class="table-card">
      <a-table 
        v-model:loading="loading" 
        :bordered="false" 
        :data="tableData"
        :pagination="{total: totalRecords, showJumper: true}"
        :size="'medium'"
        @page-change="handleChangePage"
        :stripe="true"
      >
        <template #columns>
          <a-table-column align="center" title="姓名">
            <template #cell="{ record }">
              <span class="user-name">{{ record.nickName || record.userName }}</span>
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="userName" title="账号"></a-table-column>
          <a-table-column align="center" data-index="phone" title="手机号"></a-table-column>
          <a-table-column align="center" data-index="email" title="邮箱"></a-table-column>
          <a-table-column align="center" data-index="address" title="地址"></a-table-column>
          <a-table-column align="center" data-index="area" title="地区"></a-table-column>
          <a-table-column #cell="{record}" align="center" data-index="role" title="角色">
            <a-select v-model="record.role" @change="(newRoleId)=>reviseRole(newRoleId, record)" class="table-select">
              <a-option v-for="(item,index) in roleList" :key="index" :label="item.role" :value="item.id"></a-option>
            </a-select>
          </a-table-column>
          <a-table-column #cell="{record}" align="center" data-index="type" title="用户类型">
            <a-select v-model="record.type" @change="(newTypeId)=>reviseType(newTypeId, record)" class="table-select">
              <a-option v-for="(item,index) in typeList" :key="index" :label="item.name" :value="item.id"></a-option>
            </a-select>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作" :width="120">
            <template #cell="{record}">
              <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                <a-button class="delete-button" status="danger" type="text" size="small">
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
.user-page {
  padding: 20px;
  min-height: 100%;
}

.search-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

.search-card:hover {
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.12);
}

.search-title {
  font-size: 16px;
  font-weight: 600;
  color: #1d2129;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 2px solid #f0f0f0;
  position: relative;
}

.search-title::before {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 60px;
  height: 2px;
  background: linear-gradient(90deg, #667eea 0%, #764ba2 100%);
}

.search-content {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  align-items: center;
}

.search-item {
  flex-shrink: 0;
}

.search-actions {
  display: flex;
  gap: 12px;
  margin-left: auto;
}

.search-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
  transition: all 0.3s ease;
}

.search-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(102, 126, 234, 0.4);
}

.reset-btn {
  border: 1px solid #e5e6eb;
  transition: all 0.3s ease;
}

.reset-btn:hover {
  border-color: #667eea;
  color: #667eea;
  transform: translateY(-2px);
}

.table-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

.table-card:hover {
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.12);
}

.user-name {
  font-weight: 600;
  color: #1d2129;
}

.table-select {
  width: 100%;
  min-width: 120px;
}

.delete-button {
  color: rgb(var(--danger-6));
  transition: all 0.3s ease;

  &:hover {
    background-color: rgb(var(--danger-1));
    color: rgb(var(--danger-7));
    transform: scale(1.05);
  }
}

/* 优化表格样式 */
:deep(.arco-table) {
  font-size: 14px;
}

:deep(.arco-table-th) {
  background: linear-gradient(180deg, #f7f8fa 0%, #f0f2f5 100%);
  font-weight: 600;
  color: #1d2129;
  border-bottom: 2px solid #e5e6eb;
}

:deep(.arco-table-tr:hover) {
  background: rgba(102, 126, 234, 0.04);
}

:deep(.arco-table-td) {
  border-bottom: 1px solid #f0f0f0;
}

:deep(.arco-pagination) {
  margin-top: 20px;
  justify-content: center;
}

:deep(.arco-pagination-item-active) {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-color: #667eea;
}

:deep(.arco-input-wrapper) {
  border-radius: 8px;
  transition: all 0.3s ease;
}

:deep(.arco-input-wrapper:hover) {
  border-color: #667eea;
}

:deep(.arco-input-wrapper.arco-input-focus) {
  border-color: #667eea;
  box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.1);
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .search-content {
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-item {
    width: 100%;
  }
  
  .search-item :deep(.arco-input-wrapper) {
    width: 100% !important;
  }
  
  .search-actions {
    width: 100%;
    margin-left: 0;
  }
}
</style>