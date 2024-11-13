<script setup>
import {reactive, ref, getCurrentInstance, onMounted} from "vue";
import {commentsInfoListApi} from "@/api/common.js";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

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
const handleChangePage = (current) => {
  status.current = current;
  commentsInfoListApi(status).then((res) => {
    commentsData.value = res.data.records
  })
}
//表格数据
const commentsData = ref([])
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
    <a-table :bordered="{cell:true}" :data="commentsData" :row-selection="rowSelection" @page-change="handleChangePage">
      <template #columns>
        <a-table-column align="center" data-index="page_id" title="ID" width="100"></a-table-column>
        <a-table-column align="center" data-index="for_user" title="回复对象" width="150"></a-table-column>
        <a-table-column align="center" data-index="content" title="内容"></a-table-column>
        <a-table-column :sortable="sortable" align="center" data-index="thumbs_up" title="点赞量"
                        width="100"></a-table-column>
        <a-table-column :sortable="sortable" align="center" data-index="create_time" title="评论时间"
                        width="200"></a-table-column>
        <a-table-column align="center" data-index="optional" title="操作" width="150">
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

</template>

<style scoped>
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
  margin-top: 5vh;
}
.form {
  margin-top: 3vh;

  button {
    margin-left: 15px;
  }

}
</style>