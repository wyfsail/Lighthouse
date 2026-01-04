<!--公告-->
<script setup>
import {onMounted, reactive, ref} from "vue";
import {Message} from '@arco-design/web-vue';
import {getAnnouncementListAPI, createAnnouncementAPI, deleteAnnouncementAPI} from "@/api/computer/system.js";

/*表格数据*/
const tableData = ref([]);
const totalRecords = ref(0);
const pagination = reactive({
  current: 1,
  pageSize: 10
});

/*表格数据选择*/
const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

const loading = ref(true);

// 获取数据
const fetchData = async (page = 1) => {
  loading.value = true;
  try {
    const res = await getAnnouncementListAPI({current: page, size: pagination.pageSize});
    if (res.code === 200 && res.data) {
      tableData.value = res.data.records || [];
      totalRecords.value = res.data.total || 0;
    } else {
      tableData.value = [];
      totalRecords.value = 0;
      Message.error('获取通知公告失败');
    }
    loading.value = false;
  } catch (err) {
    console.error('获取通知公告失败:', err);
    Message.error('获取数据失败');
    tableData.value = [];
    totalRecords.value = 0;
    loading.value = false;
  }
};

onMounted(() => {
  fetchData();
});

// 分页
const handlePageChange = (page) => {
  pagination.current = page;
  fetchData(page);
};

/*表单创建*/
const form = reactive({
  title: '',
  type: '',
  content: '',
})
const visible = ref(false);
const handleClick = () => {
  visible.value = true;
};
const handleOk = async () => {
  if (!form.title || !form.type || !form.content) {
    Message.warning('请填写完整信息');
    return;
  }
  
  try {
    const res = await createAnnouncementAPI(form);
    if (res.code === 200) {
      Message.success('发布成功');
      fetchData();
      visible.value = false;
      // 重置表单
      form.title = '';
      form.type = '';
      form.content = '';
    } else {
      Message.error(res.msg || '发布失败');
    }
  } catch (err) {
    console.error('创建通知公告失败:', err);
    Message.error('发布失败');
  }
};
const handleCancel = () => {
  visible.value = false;
}

/*删除操作*/
const delOk = async (record) => {
  try {
    const res = await deleteAnnouncementAPI(record.id);
    if (res.code === 200) {
      Message.success('删除成功');
      fetchData();
    } else {
      Message.error(res.msg || '删除失败');
    }
  } catch (err) {
    console.error('删除通知公告失败:', err);
    Message.error('删除失败');
  }
};

</script>

<template>
  <div class="notice-page">
    <div class="search-card">
      <div class="search-title">通知公告筛选</div>
      <div class="search-content">
        <div class="search-item">
          <a-input :style="{width:'220px'}" placeholder="请输入标题"/>
        </div>
        <div class="search-item">
          <a-select :style="{width:'220px'}" placeholder="请选择公告类型">
            <a-option>公告</a-option>
            <a-option>通知</a-option>
          </a-select>
        </div>
        <div class="search-actions">
          <a-button type="primary" class="search-btn">
            <template #icon>
              <icon-search/>
            </template>
            搜索
          </a-button>
          <a-button class="reset-btn">重置</a-button>
        </div>
      </div>
    </div>

    <div class="action-bar">
      <a-button class="add-button" type="primary" @click="handleClick">
        <template #icon>
          <icon-plus/>
        </template>
        发布公告
      </a-button>
    </div>

    <!--发布公告表单-->
    <a-modal v-model:visible="visible" @cancel="handleCancel" @ok="handleOk" :width="540">
      <template #title>
        <div class="modal-title">
          <icon-notification/>
          发布通知公告
        </div>
      </template>
      <a-form :model="form" :style="{ width: '100%' }" layout="vertical">
        <a-form-item field="title" label="公告标题">
          <a-input v-model="form.title" placeholder="请输入标题..." />
        </a-form-item>

        <a-form-item field="type" label="类型">
          <a-select v-model="form.type" allow-clear placeholder="请选择类型">
            <a-option value="公告">公告</a-option>
            <a-option value="通知">通知</a-option>
          </a-select>
        </a-form-item>

        <a-form-item field="content" label="内容">
          <a-textarea 
            v-model="form.content" 
            :max-length="200" 
            :style="{minHeight: '120px'}" 
            allow-clear 
            placeholder="请输入内容..."
            show-word-limit
          />
        </a-form-item>
      </a-form>
    </a-modal>

    <div class="table-card">
      <a-table 
        v-model:loading="loading" 
        :bordered="false" 
        :data="tableData"
        :row-selection="rowSelection" 
        :pagination="{total: totalRecords, current: pagination.current, pageSize: pagination.pageSize, showJumper: true}"
        @page-change="handlePageChange"
        :size="'medium'"
        :stripe="true"
      >
        <template #columns>
          <a-table-column align="center" data-index="id" title="序号" :width="80"></a-table-column>
          <a-table-column align="center" data-index="title" title="标题"></a-table-column>
          <a-table-column align="center" data-index="type" title="类型" :width="100">
            <template #cell="{ record }">
              <a-tag :color="record.type === '公告' ? 'blue' : 'green'">{{ record.type }}</a-tag>
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="content" title="内容" :ellipsis="true" :tooltip="true"></a-table-column>
          <a-table-column align="center" data-index="creatorName" title="创建者" :width="120"></a-table-column>
          <a-table-column align="center" title="创建时间" :width="180">
            <template #cell="{ record }">
              {{ record.createTime ? new Date(record.createTime).toLocaleString('zh-CN') : '-' }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作" :width="160">
            <template #cell="{record}">
              <a-space>
                <a-button type="primary" size="small" class="view-btn">查看</a-button>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                  <a-button status="danger" size="small" class="delete-btn">删除</a-button>
                </a-popconfirm>
              </a-space>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>
</template>


<style scoped>
.notice-page {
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
  width: 80px;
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

.action-bar {
  display: flex;
  justify-content: flex-end;
  margin-bottom: 20px;
}

.add-button {
  background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
  border: none;
  box-shadow: 0 4px 12px rgba(17, 153, 142, 0.3);
  transition: all 0.3s ease;
  padding: 0 24px;
}

.add-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(17, 153, 142, 0.4);
}

.modal-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: 600;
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

.view-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  transition: all 0.3s ease;
}

.view-btn:hover {
  transform: scale(1.05);
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
}

.delete-btn {
  transition: all 0.3s ease;
}

.delete-btn:hover {
  transform: scale(1.05);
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

:deep(.arco-tag) {
  border-radius: 6px;
  font-weight: 500;
}

:deep(.arco-input-wrapper),
:deep(.arco-select-view),
:deep(.arco-textarea-wrapper) {
  border-radius: 8px;
  transition: all 0.3s ease;
}

:deep(.arco-input-wrapper:hover),
:deep(.arco-select-view:hover),
:deep(.arco-textarea-wrapper:hover) {
  border-color: #667eea;
}

:deep(.arco-input-wrapper.arco-input-focus),
:deep(.arco-select-view-focus),
:deep(.arco-textarea-wrapper.arco-textarea-focus) {
  border-color: #667eea;
  box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.1);
}

:deep(.arco-modal) {
  border-radius: 12px;
}

:deep(.arco-modal-header) {
  border-bottom: 2px solid #f0f0f0;
  padding: 20px 24px;
}

:deep(.arco-modal-body) {
  padding: 24px;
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
  
  .search-item :deep(.arco-input-wrapper),
  .search-item :deep(.arco-select-view) {
    width: 100% !important;
  }
  
  .search-actions {
    width: 100%;
    margin-left: 0;
  }
}
</style>