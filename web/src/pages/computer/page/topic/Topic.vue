<!--帖子管理-->
<script setup>
import {getCurrentInstance, onMounted, reactive, ref} from "vue";
import {pagesInfoListApi, pageTopicListAPI} from "@/api/computer/page.js";

//选择器配置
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

const topicData = ref([])
const handleChangePage = (current) => {
  status.current = current;
  pageTopicListAPI(status).then((res) => {
    topicData.value = res.data.records
  })
}

//表格数据
const loading = ref(true);
onMounted(() => {
  pageTopicListAPI(status).then((res) => {
    topicData.value = res.data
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
        <a-input :style="{width:'200px'}" button placeholder="请输入话题..."/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
        <a-button type="primary">新增话题</a-button>
        <a-button status="danger">批量删除</a-button>
      </div>
    </div>

    <div class="form">
      <a-table v-model:loading="loading"
               v-model:selectedKeys="selectedKeys"
               :row-selection="rowSelection"
               @select="handleSelect"
               :bordered="false"
               :data="topicData"
               :size="'small'" row-key="value"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="value" title="id"></a-table-column>
          <a-table-column align="center" data-index="name" title="话题"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="create_time"
                          title="创建时间"></a-table-column>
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