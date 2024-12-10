<!--帖子管理-->
<script setup>
import {getCurrentInstance, onMounted, reactive, ref,} from "vue";
import {pageDeleteAPI, pagesInfoListApi, pageTopicListAPI, pageTypeListApi,} from "@/api/computer/page.js";
import {Message} from '@arco-design/web-vue';
import {formatDate} from "@/utils/date.js";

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

//存储表格数据
const pageData = ref([])
//分页保存总记录数
const totalRecords = ref(0)
const handleChangePage = (current) => {
  loading.value = true;
  status.current = current;
  pagesInfoListApi(status).then((res) => {
    pageData.value = res.data.records;
    totalRecords.value = res.data.total;
    loading.value = false;
  })
}
//帖子数据
const detailList = ref({
  title: '',
  content: '',
})

//文章类型话题数据
const pageTypeList = ref([])
const pageTopicList = ref([])
const loading = ref(true);
onMounted(() => {
  pagesInfoListApi(status).then((res) => {
    pageData.value = res.data.records;
    // 获取总记录数
    totalRecords.value = res.data.total;
    loading.value = false;
  })
  //获取文章类型列表
  pageTypeListApi().then((res) => {
    pageTypeList.value = res.data;
  })
  //获取文章话题列表
  pageTopicListAPI().then((res) => {
    pageTopicList.value = res.data;
  })
})

/**
 * 根据类型ID获取类型名称
 * @param {number|string} typeId - 类型的ID
 * @returns {string} - 返回对应的类型名称，如果未找到则返回 '未知类型'
 */
const getTypeName = (typeId) => {
  const type = pageTypeList.value.find(item => item.value === typeId);
  return type ? type.name : '未知类型';
};
/**
 * 根据话题ID获取话题名称
 * @param {number|string} topicId - 话题的ID
 * @returns {string} - 返回对应的话题名称，如果未找到则返回 '未知话题'
 */
const getTopicName = (topicId) => {
  const topic = pageTopicList.value.find(item => item.value === topicId);
  return topic ? topic.name : '未知话题';
};

//查看操作
const revise = ref(false);
const handleClick = async (record) => {
  detailList.value = {
    title: record.title,
    content: record.content
  }
  revise.value = true;
};
const handleOk = () => {
  detailList.value = {
    title: '',
    content: ''
  };
  revise.value = false;
};

//删除操作
const del = ref(false);
const delClick = () => {
  del.value = true;
};

const delOk = async (record) => {
  pageDeleteAPI({id: record.id}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
    } else {
      Message.error(res.msg)
    }
  })
  del.value = false;
};

</script>

<template>
  <div class="pages">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入文章类型"/>
      </div>
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入文章话题"/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
        <a-button status="danger">批量删除</a-button>
      </div>
    </div>


    <div class="form">
      <a-table v-model:loading="loading"
               v-model:selectedKeys="selectedKeys"
               :row-selection="rowSelection"
               @select="handleSelect"
               :bordered="false"
               :data="pageData"
               :pagination="{total: totalRecords,showJumper: true}"
               :size="'small'" row-key="id"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="id"></a-table-column>
          <a-table-column align="center" data-index="type" title="类型">
            <template #cell="{ record }">
<!--              {{ getTypeName(record.type) }}-->
              {{ record.type }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="topic" title="话题">
            <template #cell="{ record }">
<!--              {{ getTopicName(record.topic) }}-->
              {{ record.topic }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="title" title="标题"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="commonNum" title="评论数"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="thumbsUpNum" title="点赞数"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="createTime" title="创建时间">
            <template #cell="{record}">
              {{ formatDate(record.createTime) }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-space>
                <a-button class="edit-button" type="text" @click="handleClick(record)">
                  <template #icon>
                    <icon-search/>
                  </template>
                  查看
                </a-button>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                  <a-button class="delete-button" status="danger" type="text" @click="delClick">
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

    <!--查看-->
    <a-modal v-model:visible="revise" @ok="handleOk">
      <template #title>
        帖子内容
      </template>
      <a-form v-model="detailList" :style="{ width: '450px' }">
        <a-form-item field="title" label="帖子标题">
          <a-input v-model="detailList.title"/>
        </a-form-item>
        <a-form-item field="content" label="帖子内容">
          <a-textarea v-model="detailList.content" auto-size/>
        </a-form-item>
      </a-form>
    </a-modal>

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

.edit-button {
  color: rgb(var(--primary-6));

  &:hover {
    background-color: rgb(var(--primary-1));
    color: rgb(var(--primary-7));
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