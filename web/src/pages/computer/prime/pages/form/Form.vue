
<template>
  <div class="form">
    <a-table :data="pageData" :bordered="{cell:true}" :row-selection="rowSelection" @page-change="handleChangePage">
      <template #columns>
        <a-table-column title="id" data-index="id" width="100" align="center"></a-table-column>
        <a-table-column title="话题" data-index="topic" align="center"></a-table-column>
        <a-table-column title="标题" data-index="title" align="center"></a-table-column>
        <a-table-column title="评论数" data-index="common_num" :sortable="sortable" width="100" align="center"></a-table-column>
        <a-table-column title="点赞数" data-index="thumbs_up_num" :sortable="sortable" width="100" align="center"></a-table-column>
        <a-table-column title="创建时间" data-index="create_time" :sortable="sortable" width="200" align="center"></a-table-column>
        <a-table-column title="评论地区" data-index="type" width="150" align="center"></a-table-column>
        <a-table-column title="操作" data-index="optional" width="150" align="center">
          <template #cell="{record}" class="option" >
            <a-space>
              <a-button type="primary" @click="handleClick(record)">查看</a-button>
              <a-button status="danger" @click="delClick">删除</a-button>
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
    <a-form v-model="detailList" :style="{ width: '400px' }">
      <a-form-item field="title" label="帖子标题">
        <a-input v-model="detailList.title" disabled/>
      </a-form-item>
      <a-form-item field="content" label="帖子内容">
        <a-textarea v-model="detailList.content" :style="{ height:'200px' }" disabled/>
      </a-form-item>
    </a-form>
  </a-modal>
<!--删除-->
  <a-modal v-model:visible="del" @ok="delOk">
    <template #title>
      提醒
    </template>
    <div>此操作不可逆</div>
    <div>是否确认删除</div>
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
    pageData.value=res.data.records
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

.form {
  margin-top: 3vh;
}
</style>