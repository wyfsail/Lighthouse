<!--角色管理-->
<script setup>
import {getCurrentInstance, onMounted, reactive, ref} from "vue";
import {getRoleListAPI, getRoleTree, deleteRoleAPI} from "@/api/computer/system.js";
import {updateRole} from "@/api/permission.js";
import {Message} from "@arco-design/web-vue";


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
const roleData = ref([])
const handleChangePage = (status) => {
  getRoleListAPI(status).then((res) => {
    roleData.value = res.data.records
  })
}

//表格数据
const RoleTree = ref([]);
const loading = ref(true);
onMounted(() => {
  getRoleListAPI().then((res) => {
    roleData.value = res.data
    loading.value = false;
  })
  getRoleTree().then((res) => {
    RoleTree.value = res.data.map(item => ({
      title: item.name,
      key: item.value,
      children: item.children ? item.children.map(child => ({
        title: child.name,
        key: child.value,
        children: child.children || [],
      })) : []
    }))
  })
})


//修改操作
const revise = ref(false);
const updatePermission = reactive({
  role: "",
  permissions: [],
});
const handleClick = async (record) => {
  Object.assign(updatePermission, record);
  revise.value = true;
  updatePermission.role = record.id;
};
const handleOk = () => {
  updateRole(updatePermission).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
    } else {
      Message.error(res.msg)
    }
  })
  revise.value = false;
};

//删除操作
const delOk = (record) => {
  deleteRoleAPI({id: record.id}).then((res) => {
    if (res.code === 200) {
      Message.success(res.msg)
      // 刷新
      getRoleListAPI().then((res) => {
        roleData.value = res.data
      })
    } else {
      Message.error(res.msg)
    }
  })
};

</script>

<template>
  <div class="role">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入角色名称"/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="form">
      <a-table v-model:loading="loading" :bordered="false" :data="roleData"
               :size="'small'"
               @page-change="handleChangePage">
        <template #columns>
          <a-table-column align="center" data-index="id" title="id"></a-table-column>
          <a-table-column align="center" data-index="role" title="角色名称"></a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-space>
                <a-button class="edit-button" type="text" @click="handleClick(record)">
                  <template #icon>
                    <icon-edit/>
                  </template>
                  修改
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

    <!--修改-->
    <a-modal v-model:visible="revise" @ok="handleOk">
      <template #title>
        权限修改
      </template>
      <a-form :model="updatePermission" :style="{ width: '450px' }">
        <a-form-item field="role" label="角色ID">
          <a-input v-model="updatePermission.role"></a-input>
        </a-form-item>
        <!-- 菜单权限树 -->
        <a-form-item label="菜单权限">
          <div style="height: 200px;width: 400px;border: #e8e2e2 solid 1px; border-radius: 5px">
            <a-tree
                v-model:checked-keys="updatePermission.permissions"
                :checkable="true"
                :data="RoleTree"
                :tree-check-strictly="true"
                :virtualListProps="{height: 200}"
            />
          </div>
        </a-form-item>
      </a-form>
    </a-modal>

  </div>
</template>


<style scoped>

.top {
  display: flex;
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