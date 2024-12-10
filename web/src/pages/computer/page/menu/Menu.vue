<script setup>
import {reactive, ref, onMounted,} from "vue";
import {Message} from '@arco-design/web-vue';
import {addMenuAPI, getMenuList, updateMenuAPI, deleteMenuAPI} from "@/api/computer/menu.js";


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
      <a-button class="add-button" type="outline" @click="menuAddClick">
        <template #icon>
          <icon-plus/>
        </template>
        新增
      </a-button>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" :bordered="false" :data="menuList"
               :size="'small'"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="ID"></a-table-column>
          <a-table-column align="center" data-index="name" title="菜单名称"></a-table-column>
          <a-table-column align="center" data-index="type" title="类型"></a-table-column>
          <a-table-column align="center" data-index="url" title="链接"></a-table-column>
          <a-table-column align="center" data-index="permission" title="权限标识"></a-table-column>
          <a-table-column align="center" data-index="icon" title="图标"></a-table-column>
          <a-table-column align="center" data-index="parent" title="父菜单id"></a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-space>
                <a-button class="edit-button" type="text" @click="updateMenuClick(record)">
                  <template #icon>
                    <icon-edit/>
                  </template>
                  修改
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
          <a-option value="0">无父菜单</a-option>
          <a-option v-for="(item) in menuList" :value="item.id">{{ item.name }}</a-option>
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
          <a-option value="0">无父菜单</a-option>
          <a-option v-for="(item) in menuList" :value="item.id">{{ item.name }}</a-option>
        </a-select>
      </a-form-item>
    </a-form>
  </a-modal>

</template>

<style scoped>

.top {
  display: flex;
  margin-top: 3vh;
}

.add-button {
  margin-left: 20px;
  background: #ECF5FF;
  border-color: #A0CFFF;
  color: #409EFF;

  &:hover {
    transform: translateY(-1px);
    background: #409EFF;
    color: #FFFFFF;
    box-shadow: 0 4px 8px rgba(var(--primary-6), 0.2);
  }

  transition: all 0.3s ease;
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