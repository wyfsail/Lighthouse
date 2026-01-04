<script setup>
import {reactive, ref, getCurrentInstance, onMounted} from "vue";
import {commentsInfoListApi, commentsDelete} from "@/api/computer/common.js";
import {formatDate} from "@/utils/date.js";
import {Message} from "@arco-design/web-vue";

/**
 * 选择器配置
 * @type {Reactive<{type: string, showCheckedAll: boolean}>}
 */
const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});
/**
 * 表格数据
 * @type {Ref<UnwrapRef<*[]>, UnwrapRef<*[]> | *[]>}
 */
const commentsData = ref([])
/**
 * 选择行数据
 * @type {Ref<UnwrapRef<string[]>, UnwrapRef<string[]> | string[]>}
 */
const selectedKeys = ref([]);
/**
 * 排序配置
 * @type {Reactive<{sortDirections: string[]}>}
 */
const sortable = reactive({
  sortDirections: ['ascend', 'descend']
})
/**
 * 上下文
 */
const {proxy} = getCurrentInstance();
/**
 * 分页器状态
 * @type {Reactive<{current: number, size: number}>}
 */
const status = reactive({
  current: 0,
  size: 10
})
/**
 * 切换页面
 * @param current
 */
const totalRecords = ref(0);  // 用于保存总记录数
const handleChangePage = (current) => {
  loading.value = true;
  status.current = current;
  commentsInfoListApi(status).then((res) => {
    commentsData.value = res.data.records;
    totalRecords.value = res.data.total;
    loading.value = false;
  })
}
/**
 * 选择数据
 * @param rowKeys
 * @param rowKey
 * @param record
 */
const handleSelect = (rowKeys, rowKey, record) => {
  console.log(rowKeys, rowKey, record)
}

const loading = ref(true); //初始化加载动画
onMounted(() => {
  commentsInfoListApi(status).then((res) => {
    commentsData.value = res.data.records;
    totalRecords.value = res.data.total;
    loading.value = false;
  })
})

// 查看操作
const revise = ref(false);
const handleClick = () => {
  revise.value = true;
};
const handleOk = () => {
  revise.value = false;
};
const handleCancel = () => {
  revise.value = false;
}

const form = reactive({
  title: '',
  comments: '',
})

//删除操作
const delOk = (record) => {
  commentsDelete({id: record.id}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
      // 刷新列表
      commentsInfoListApi(status).then((res) => {
        commentsData.value = res.data.records;
        totalRecords.value = res.data.total;
      })
    } else {
      Message.error(res.msg)
    }
  })
};

</script>

<template>
  <div class="comments">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入文章id"/>
      </div>
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入评论地区"/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
        <a-button status="danger">批量删除</a-button>
      </div>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" v-model:selectedKeys="selectedKeys" :bordered="false"
               :data="commentsData"
               :pagination="{total: totalRecords,showJumper: true}"
               :row-selection="rowSelection" :size="'small'" row-key="id"
               @select="handleSelect"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="ID"></a-table-column>
          <a-table-column align="center" data-index="pageId" title="回复文章id"></a-table-column>
          <a-table-column align="center" data-index="content" title="内容"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="thumbsUp"
                          title="点赞量"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="createTime"
                          title="评论时间">
            <template #cell="{record}">
              {{ formatDate(record.createTime) }}
            </template>
          </a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-space>
                <a-button class="edit-button" type="text" @click="handleClick">
                  <template #icon>
                    <icon-search/>
                  </template>
                  查看
                </a-button>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                  <a-button class="delete-button" status="danger" type="text">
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
    <a-modal v-model:visible="revise" @cancel="handleCancel" @ok="handleOk">
      <template #title>
        评论内容
      </template>
      <a-form :model="form" :style="{ width: '400px' }">
        <a-form-item field="comments" label="评论内容">
          <a-textarea :style="{height: '100px'}" disabled placeholder="评论内容..." show-word-limit/>
        </a-form-item>
      </a-form>
    </a-modal>
  </div>
</template>

<style lang="scss" scoped>

.top {
  display: flex;
  align-items: center;
  margin-top: 3vh;
  margin-left: 10px;

  div {
    margin-left: 10px;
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