<script setup>
import {reactive, ref, getCurrentInstance, onMounted} from "vue";
import {commentsInfoListApi} from "@/api/common.js";
import {formatDate} from "@/utils/date.js";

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
const handleChangePage = (current) => {
  status.current = current;
  commentsInfoListApi(status).then((res) => {
    commentsData.value = res.data.records
  })
}
/**
 * 选择数据
 * @param rowKeys
 * @param rowKey
 * @param record
 */
const handleSelect=(rowKeys,rowKey, record)=>{
  console.log(rowKeys,rowKey, record)
}

onMounted(() => {
  commentsInfoListApi(status).then((res) => {
    commentsData.value = res.data.records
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
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = () => {
  del.value = false;
};

</script>

<template>
  <div class="comments">
  <div class="top">
    <div>
      <span>用户名称：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
    </div>
    <div>
      <span>评论地区：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入评论地区" button/>
    </div>
    <div>
      <a-button type="primary">搜索</a-button>
      <a-button>重置</a-button>
    </div>
  </div>
  <div class="set">
    <a-button status="danger">批量删除</a-button>
  </div>
  <div class="form">
    <a-table :bordered="{cell:true}" row-key="id" @select="handleSelect" :size="'small'" v-model:selectedKeys="selectedKeys" :data="commentsData" :row-selection="rowSelection" @page-change="handleChangePage">
      <template #columns>
        <a-table-column align="center" data-index="page_id" title="ID" :width="100"></a-table-column>
        <a-table-column align="center" data-index="for_user" title="回复对象" :width="150"></a-table-column>
        <a-table-column align="center" data-index="content" title="内容"></a-table-column>
        <a-table-column :sortable="sortable" align="center" data-index="thumbsUp" title="点赞量"
                        :width="100"></a-table-column>
        <a-table-column :sortable="sortable" align="center" data-index="createTime" title="评论时间"
                        :width="200">
          <template #cell="{record}">
            {{formatDate(record.createTime)}}
          </template>
        </a-table-column>
        <a-table-column align="center" data-index="optional" title="操作" :width="150">
          <template #cell="{record}" class="option">
            <a-space>
              <a-button type="primary" @click="handleClick">查看</a-button>
              <a-popconfirm content="此操作不可逆，你确定要删除吗？" type="warning" position="tr">
                <a-button status="danger" @click="delClick" @ok="delOk">删除</a-button>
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

<style scoped lang="scss">
.comments{
  margin: 30px;
}
span {
  color: black;
}
.top {
  display: flex;
  align-items: center;
  div{
    margin-left: 30px;
  }
  button {
    margin-left: 20px;
  }
}
.set{
  display: flex;
  margin-top: 3vh;
}
.form {
  margin-top: 3vh;

  button {
    margin-left: 15px;
  }

}
</style>