<script setup>
import {reactive, ref, onMounted, getCurrentInstance} from "vue";
import {Message} from '@arco-design/web-vue';
import {addMenuAPI, getMenuList, updateMenuAPI, deleteMenuAPI} from "@/api/menu.js";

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
  getMenuList().then((res) => {
    menuData.value = res.data.records
  })
}

//菜单列表数据
const menuList = ref()
const loading = ref(true);
onMounted(() => {
  getMenuList().then((res) => {
    menuList.value = res.data
    loading.value = false;
  })
})

//菜单新增
// 定义新增菜单的表单数据
const newMenu = reactive({
  id: "",
  name: "",
  type: "",
  url: "",
  permission: "",
  icon: "",
  parent: 0,
  deleted: 0
});
const addMenu = ref(false);
const menuAddClick = async () => {
  getMenuList().then((res) => {
    menuList.value = res.data
  })
  console.log(menuList.value)
  addMenu.value = true;
};
const addOk = async () => {
  addMenuAPI(newMenu).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
      //更新菜单
      getMenuList().then((res) => {
        menuList.value = res.data
      })
    } else {
      Message.error(res.msg)
    }
  })
  addMenu.value = false;
};

//菜单修改
const updateMenu = ref(false);
// 用于存储正在编辑的菜单数据
const updateMenuData = reactive({
  id: "",
  name: "",
  type: "",
  url: "",
  permission: "",
  icon: "",
  parent: 0,
  deleted: 0
});
const updateMenuClick = async (record) => {
  // 将当前行数据赋值给 updateMenuData，填充到表单中
  Object.assign(updateMenuData, record);
  updateMenu.value = true;
};
const updateOk = () => {
  updateMenuAPI(updateMenuData).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
      //更新菜单
      getMenuList().then((res) => {
        menuList.value = res.data
      })
    } else {
      Message.error(res.msg)
    }
  })
  updateMenu.value = false;
};

//删除操作
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = async (record) => {
  deleteMenuAPI({id: record.id}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
      //更新菜单
      getMenuList().then((res) => {
        menuList.value = res.data
      })
    } else {
      Message.error(res.msg)
    }
  })
  del.value = false;
};
</script>

<template>
  <div class="menu">
    <div class="top">
      <a-button type="primary" @click="menuAddClick">新增</a-button>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" :bordered="{cell:true}" :data="menuList" @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="ID"></a-table-column>
          <a-table-column align="center" data-index="name" title="菜单名称" width="120"></a-table-column>
          <a-table-column align="center" data-index="type" title="类型"></a-table-column>
          <a-table-column align="center" data-index="url" title="链接" width="200"></a-table-column>
          <a-table-column align="center" data-index="permission" title="权限标识" width="200"></a-table-column>
          <a-table-column align="center" data-index="icon" title="图标" width="150"></a-table-column>
          <a-table-column align="center" data-index="parent" title="父菜单id"></a-table-column>
          <a-table-column align="center" data-index="optional" title="操作" width="150">
            <template #cell="{record}" class="option">
              <a-space>
                <a-button type="primary" @click="updateMenuClick(record)">修改</a-button>
                <a-popconfirm content="此操作不可逆，你确定要删除吗？" position="tr" type="warning" @ok="delOk(record)">
                  <a-button status="danger" @click="delClick()">删除</a-button>
                </a-popconfirm>
              </a-space>
            </template>
          </a-table-column>
        </template>

      </a-table>
    </div>
  </div>

  <!--新增-->
  <a-modal v-model:visible="addMenu" @ok="addOk">
    <template #title>
      新增菜单
    </template>
    <a-form :model="newMenu" :style="{ width: '450px' }">
      <a-form-item field="name" label="菜单名称">
        <a-input v-model="newMenu.name"/>
      </a-form-item>
      <a-form-item field="type" label="类型">
        <a-input v-model="newMenu.type"/>
      </a-form-item>
      <a-form-item field="url" label="链接">
        <a-input v-model="newMenu.url"/>
      </a-form-item>
      <a-form-item field="permission" label="角色权限">
        <a-input v-model="newMenu.permission"/>
      </a-form-item>
      <a-form-item field="icon" label="图标">
        <a-input v-model="newMenu.icon"/>
      </a-form-item>
      <a-form-item field="parent" label="父菜单id">
        <a-select v-model="newMenu.parent">
          <a-option :title="`ID: 0, 无父菜单`">0</a-option>
          <a-option v-for="(item) in menuList" :title="`ID: ${item.id}, 菜单名称: ${item.name}`">{{ item.id }}</a-option>
        </a-select>
      </a-form-item>
    </a-form>
  </a-modal>

  <!--修改-->
  <a-modal v-model:visible="updateMenu" @ok="updateOk">
    <template #title>
      修改菜单
    </template>
    <a-form :model="updateMenuData" :style="{ width: '450px' }">
      <a-form-item field="name" label="菜单名称">
        <a-input v-model="updateMenuData.name"/>
      </a-form-item>
      <a-form-item field="type" label="类型">
        <a-input v-model="updateMenuData.type"/>
      </a-form-item>
      <a-form-item field="url" label="链接">
        <a-input v-model="updateMenuData.url"/>
      </a-form-item>
      <a-form-item field="permission" label="角色权限">
        <a-input v-model="updateMenuData.permission"/>
      </a-form-item>
      <a-form-item field="icon" label="图标">
        <a-input v-model="updateMenuData.icon"/>
      </a-form-item>
      <a-form-item field="parent" label="父菜单id">
        <a-select v-model="updateMenuData.parent">
          <a-option :title="`ID: 0, 无父菜单`">0</a-option>
          <a-option v-for="(item) in menuList" :title="`ID: ${item.id}, 菜单名称: ${item.name}`">{{ item.id }}</a-option>
        </a-select>
      </a-form-item>
    </a-form>
  </a-modal>

</template>

<style scoped>
.menu {
  margin: 30px;
}

.top {
  margin-right: 70vw;
  margin-top: 3vh;
}

.form {
  margin: 20px;
}
</style>