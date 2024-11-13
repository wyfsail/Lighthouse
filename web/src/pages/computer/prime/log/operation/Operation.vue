<!--帖子管理-->

<template>
  <div class="type">
    <div class="top">
      <div>
        <span>操作日志：</span>
        <a-input :style="{width:'200px'}" button placeholder="请输入用户名称"/>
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
      <a-table :bordered="{cell:true}" :data="topicData" :row-selection="rowSelection" @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="id" width="100"></a-table-column>
          <a-table-column align="center" data-index="topic" title="用户id"></a-table-column>
          <a-table-column align="center" data-index="topic" title="日志内容"></a-table-column>
          <a-table-column align="center" data-index="topic" title="操作类型"></a-table-column>
          <a-table-column align="center" data-index="topic" title="操作地址"></a-table-column>
          <a-table-column :sortable="sortable" align="center" data-index="create_time" title="创建时间"></a-table-column>
          <a-table-column align="center" data-index="optional" title="操作" width="150">
            <template #cell="{record}" class="option">
              <a-space>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning">
                  <a-button status="danger" @click="delClick" @ok="delOk">删除</a-button>
                </a-popconfirm>
              </a-space>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>
</template>

<script setup>
import {getCurrentInstance, onMounted, reactive, ref} from "vue";
import {pagesInfoListApi} from "@/api/page.js";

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
  pagesInfoListApi(status).then((res) => {
    topicData.value = res.data.records
  })
}
//表格数据
const topicData = ref([])


onMounted(() => {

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

<style scoped>
.type {
  margin: 30px;
}

.top {
  display: flex;
  align-items: center;

  div {
    margin-left: 40px
  }

  button {
    margin-left: 30px;
  }
}

span {
  color: black;
}

.set {
  display: flex;
  margin-top: 5vh;
}

.form {
  margin-top: 3vh;
}
</style>