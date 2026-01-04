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
  <div class="notice">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入标题"/>
      </div>
      <div>
        <a-select :style="{width:'200px'}" placeholder="请选择公告类型">
          <a-option>公告</a-option>
          <a-option>通知</a-option>
        </a-select>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="add">
      <a-button class="add-button" type="outline" @click="handleClick">
        <template #icon>
          <icon-plus/>
        </template>
        发布
      </a-button>
    </div>

    <!--发布公告表单-->
    <a-modal v-model:visible="visible" @cancel="handleCancel" @ok="handleOk">
      <template #title>
        发布内容
      </template>
      <a-form :model="form" :style="{ width: '400px' }">
        <a-form-item field="title" label="公告标题">
          <a-input placeholder="请输入标题..."/>
        </a-form-item>

        <a-form-item field="type" label="类型">
          <a-select v-model="form.type" allow-clear placeholder="请选择类型">
            <a-option value="公告">公告</a-option>
            <a-option value="通知">通知</a-option>
          </a-select>
        </a-form-item>

        <a-form-item field="content" label="内容">
          <a-textarea v-model="form.content" :max-length="200" :style="{height: '100px'}" allow-clear placeholder="请输入内容..."
                      show-word-limit/>
        </a-form-item>
      </a-form>
    </a-modal>

    <div class="form">
      <a-table 
        v-model:loading="loading" 
        :bordered="false" 
        :data="tableData"
        :row-selection="rowSelection" 
        :pagination="{total: totalRecords, current: pagination.current, pageSize: pagination.pageSize, showJumper: true}"
        @page-change="handlePageChange"
        :size="'small'">
        <template #columns>
          <a-table-column align="center" data-index="id" title="序号"></a-table-column>
          <a-table-column align="center" data-index="title" title="标题"></a-table-column>
          <a-table-column align="center" data-index="type" title="类型"></a-table-column>
          <a-table-column align="center" data-index="content" title="内容" :ellipsis="true" :tooltip="true"></a-table-column>
          <a-table-column align="center" data-index="creatorName" title="创建者"></a-table-column>
          <a-table-column align="center" title="创建时间">
            <template #cell="{ record }">
              {{ record.createTime ? new Date(record.createTime).toLocaleString('zh-CN') : '-' }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}">
              <a-space>
                <a-button type="primary" size="small">查看</a-button>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                  <a-button status="danger" size="small">删除</a-button>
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

.form {
  margin: 20px;
}

.top {
  display: flex;
  align-items: center;
  margin-top: 3vh;
  margin-left: 10px;

  div {
    margin-left: 10px
  }

  button {
    margin-left: 10px;
  }
}

.add {
  display: flex;
  margin: 20px;

  .add-button {
    background: #ECF5FF;
    border-color: #A0CFFF;
    color: #409EFF;

    &:hover {
      transform: translateY(-1px);
      background: #409EFF;
      color: #FFFFFF;
      box-shadow: 0 4px 8px rgba(var(--primary-6), 0.2);
    }

    transition: all 0.3s ease;
  }
}

span {
  color: black;
}
</style>