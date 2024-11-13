<script setup>
import {reactive, ref, onMounted, getCurrentInstance} from "vue";
import {
  userMenuList
} from "@/api/system.js";
import {Message} from '@arco-design/web-vue';

//上下文
const {proxy} = getCurrentInstance();
//分页器状态
const status = reactive({
  current: 0,
  size: 10
})
//表格数据
const menuData = ref([])
const handleChangePage = () => {
  userMenuList().then((res) => {
    menuData.value = res.data.records
  })
}

//菜单列表数据
const menuList = ref()
onMounted(() => {
  userMenuList().then((res) => {
    menuList.value = res.data
  })
})


//菜单新增

//菜单修改

</script>

<template>
  <div class="menu">
    <div class="top">
      <a-button type="primary">新增</a-button>
    </div>
    <div class="form">
      <a-table :bordered="{cell:true}" :data="menuList" @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="ID" width="100"></a-table-column>
          <a-table-column align="center" data-index="name" title="名称" width="100"></a-table-column>
          <a-table-column align="center" data-index="type" title="类型"></a-table-column>
          <a-table-column align="center" data-index="url" title="链接"></a-table-column>
          <a-table-column align="center" data-index="permission" title="角色" width="200"></a-table-column>
          <a-table-column align="center" data-index="icon" title="图标" width="150"></a-table-column>
          <a-table-column align="center" data-index="parent" title="父菜单id" width="130"></a-table-column>
          <a-table-column title="操作" data-index="optional" width="150" align="center">
            <template #cell="{record}" class="option" >
              <a-space>
                <a-button type="primary" @click="handleClick">修改</a-button>
                <a-button status="danger" @click="delClick">删除</a-button>
              </a-space>
            </template>
          </a-table-column>
        </template>

      </a-table>
    </div>
  </div>


</template>

<style scoped>
.menu {
  margin: 30px;
}
.top{
  margin-right: 70vw;
  margin-top: 5vh;
}
.form {
  margin: 20px;
}
</style>