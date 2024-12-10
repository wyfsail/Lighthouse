<!--帖子管理-->
<script setup>
import {getCurrentInstance, onMounted, reactive, ref} from "vue";
import {sysLogListAPI} from "@/api/computer/log.js";
import {formatDate} from "@/utils/date.js";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});
//选择行数据
const selectedKeys = ref([]);
//选择数据
const handleSelect = (rowKeys, rowKey, record) => {
  console.log(rowKeys, rowKey, record)
}

const sortable = reactive({
  sortDirections: ['ascend', 'descend']
})

//上下文
const {proxy} = getCurrentInstance();
//分页器状态
const status = reactive({
  current: 0,
  size: 10
})

const logData = ref([])
const totalRecords = ref(0);  // 用于保存总记录数
const handleChangePage = (current) => {
  loading.value = true;
  status.current = current;
  sysLogListAPI(status).then((res) => {
    logData.value = res.data.records;
    totalRecords.value = res.data.total;
    loading.value = false;
  })
}

//表格数据
const loading = ref(true)
onMounted(() => {
  sysLogListAPI(status).then((res) => {
    logData.value = res.data.records
    totalRecords.value = res.data.total;  // 获取总记录数
    loading.value = false
  })
})

//查看操作
const revise = ref(false);
const handleClick = async () => {

  revise.value = true;
};
const handleOk = () => {

  revise.value = false;
};

//删除操作
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = () => {
  del.value = false;
};

</script>

<template>
  <div class="type">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入用户名称"/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
        <a-button status="danger">批量删除</a-button>
      </div>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" v-model:selectedKeys="selectedKeys" :bordered="false" :data="logData"
               :pagination="{total: totalRecords,showJumper: true}" :row-selection="rowSelection" :size="'small'"
               row-key="id"
               @select="handleSelect"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="id"></a-table-column>
          <a-table-column align="center" data-index="user.nickname" title="用户名"></a-table-column>
          <a-table-column align="center" data-index="msg" title="日志内容"></a-table-column>
          <a-table-column align="center" data-index="ip" title="IP地址"></a-table-column>
          <a-table-column align="center" data-index="ipType" title="IP类型"></a-table-column>
          <a-table-column align="center" data-index="ipRegion" title="IP地区"></a-table-column>
          <a-table-column align="center" data-index="createTime" title="创建时间">
            <template #cell="{record}">
              {{ formatDate(record.createTime) }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-space>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning">
                  <a-button class="delete-button" status="danger" type="text" @click="delClick" @ok="delOk">
                    <template #icon>
                      <icon-delete/>
                    </template>
                    删除
                  </a-button>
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

.form {
  margin: 20px;
}

.delete-button {
  color: rgb(var(--danger-6));

  &:hover {
    background-color: rgb(var(--danger-1));
    color: rgb(var(--danger-7));
  }
}
</style>