<script setup>
import {getCurrentInstance, onMounted, reactive, ref,} from "vue";
import {userMethodListAPI} from "@/api/method.js";
import {formatDate} from "@/utils/date.js";

//上下文
const {proxy} = getCurrentInstance();
//分页器状态
const status = reactive({
  current: 0,
  size: 10
})

//存储表格数据
const methodData = ref([])
//分页保存总记录数
const totalRecords = ref(0)
const handleChangePage = (current) => {
  status.current = current;
  userMethodListAPI(status).then((res) => {
    methodData.value = res.data.records;
    totalRecords.value = res.data.total;
  })
}

onMounted(() => {
  userMethodListAPI(status).then((res) => {
    methodData.value = res.data.records;
  })
})

</script>

<template>

 <div class="Method">
   <div class="left">
     <a-input-search :style="{width:'200px'}" placeholder="请输入用户名称"/>

   </div>
   <div class="right">
   <div class="chart">
     数据
   </div>
   <div class="form">
     <a-table size="small">
       <template #columns>
         <a-table-column align="center" data-index="id" title="id" :width="100"></a-table-column>
         <a-table-column align="center" data-index="type" title="类型" :width="150"></a-table-column>
         <a-table-column align="center" data-index="topic" title="话题"></a-table-column>
         <a-table-column align="center" data-index="title" title="标题"></a-table-column>
         <a-table-column align="center" data-index="commonNum" title="评论数" :width="100"></a-table-column>
         <a-table-column align="center" data-index="thumbsUpNum" title="点赞数" :width="100"></a-table-column>
         <a-table-column align="center" data-index="createTime" title="创建时间" :width="200"></a-table-column>
         <a-table-column align="center" data-index="optional" title="操作" :width="150"></a-table-column>
       </template>
     </a-table>
   </div>
   </div>
 </div>


</template>

<style scoped>
.Method{
  color:black;
  display: flex;
}
.left{
  padding: 10px;
  width:200px;
  height:80vh;
}
.right{
  display: flex;
  padding: 10px;
  flex-direction: column;
  width: 80%;
}
.chart{
  height: 100px;
}
.form{

}

</style>