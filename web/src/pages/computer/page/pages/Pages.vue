<!--帖子管理-->

<template>

  <div class="top">
    <div>
      <span>用户名称：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
    </div>
    <div>
      <span>发布地区：</span>
      <a-input :style="{width:'200px'}" placeholder="请输入发布地区" button/>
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
    <a-table :data="pageData" :bordered="{cell:true}" :row-selection="rowSelection" @page-change="handleChangePage">
      <template #columns>
        <a-table-column title="id" data-index="id" width="100" align="center"></a-table-column>
        <a-table-column title="话题" data-index="topic" align="center"></a-table-column>
        <a-table-column title="标题" data-index="title" align="center"></a-table-column>
        <a-table-column title="评论数" data-index="common_num" :sortable="sortable" width="100" align="center"></a-table-column>
        <a-table-column title="点赞数" data-index="thumbs_up_num" :sortable="sortable" width="100" align="center"></a-table-column>
        <a-table-column title="创建时间" data-index="create_time" :sortable="sortable" width="200" align="center"></a-table-column>
        <a-table-column title="类型" data-index="type" width="150" align="center"></a-table-column>
        <a-table-column title="操作" data-index="optional" width="150" align="center">
          <template #cell="{record}" class="option" >
            <a-space>
              <a-button type="primary" @click="handleClick(record)">查看</a-button>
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
  <a-modal v-model:visible="revise" @ok="handleOk">
    <template #title>
      帖子内容
    </template>
    <a-form v-model="detailList" :style="{ width: '450px' }" disabled>
      <a-form-item field="title" label="帖子标题">
        <a-input v-model="detailList.title" />
      </a-form-item>
      <a-form-item field="content" label="帖子内容">
        <a-textarea v-model="detailList.content" auto-size />
      </a-form-item>
    </a-form>
  </a-modal>

</template>

<script setup>
import {getCurrentInstance, onMounted, reactive,ref} from "vue";
import {pageDetailAPI, pagesInfoListApi} from "@/api/page.js";

const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

const sortable = reactive({
  sortDirections: ['ascend', 'descend']
})

//上下文
const {proxy}=getCurrentInstance();
//分页器状态
const status=reactive({
  current:0,
  size:10
})
const handleChangePage=(current)=>{
  status.current=current;
  pagesInfoListApi(status).then((res)=>{
    pageData.value=res.data.records
  })
}
//表格数据
const pageData=ref([])
//帖子数据
const detailList=ref({
  title:'',
  content:'',
})

onMounted(()=>{
  pagesInfoListApi(status).then((res)=>{
    pageData.value=res.data.records;
  })
})

//查看操作
const revise = ref(false);
const handleClick = async (record) => {
  pageDetailAPI({id:record.id}).then((res)=>{
    detailList.value=res.data
  })
  revise.value = true;
};
const handleOk = () => {
  detailList.value = {
    title:'',
    content:''
  };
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
.top {
  display: flex;
  align-items: center;
  div{margin-left: 40px}
  button {
    margin-left: 30px;
  }
}
span {
  color: black;
}
.set{
  display: flex;
  margin-top: 5vh;
}
.form {
  margin-top: 3vh;
}
</style>