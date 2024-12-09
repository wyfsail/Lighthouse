<!--公告-->
<script setup>
import {onMounted, reactive, ref} from "vue";

/*表格数据选择*/
const rowSelection = reactive({
  type: 'checkbox',
  showCheckedAll: true,
});

const loading = ref(true);
onMounted(() => {

})

/*表单创建*/
const form = reactive({
  title: '',
  type: '',
  post: '',
})
const visible = ref(false);
const handleClick = () => {
  visible.value = true;
};
const handleOk = () => {
  visible.value = false;
};
const handleCancel = () => {
  visible.value = false;
}

/*删除操作*/
const del = ref(false);
const delClick = () => {
  del.value = true;
};
const delOk = () => {
  del.value = false;
};

</script>

<template>
  <div class="notice">
    <div class="top">
      <div>
        <a-input :style="{width:'200px'}" button placeholder="请输入标题"/>
      </div>
      <div>
        <a-select :style="{width:'200px'}" placeholder="请选择公告类型">
          <a-option>公告</a-option>
          <a-option>通知</a-option>
        </a-select>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="add">
      <a-button class="add-button" type="outline" @click="handleClick">
        <template #icon>
          <icon-plus/>
        </template>
        发布
      </a-button>
    </div>

    <!--发布公告表单-->
    <a-modal v-model:visible="visible" @cancel="handleCancel" @ok="handleOk">
      <template #title>
        发布内容
      </template>
      <a-form :model="form" :style="{ width: '400px' }">
        <a-form-item field="title" label="公告标题">
          <a-input placeholder="请输入标题..."/>
        </a-form-item>

        <a-form-item field="type" label="类型">
          <a-select allow-clear placeholder="请选择类型">
            <a-option>公告</a-option>
            <a-option>通知</a-option>
          </a-select>
        </a-form-item>

        <a-form-item field="post" label="Post">
          <a-textarea :max-length="80" :style="{height: '100px'}" allow-clear placeholder="请输入内容..."
                      show-word-limit/>
        </a-form-item>
      </a-form>
    </a-modal>

    <div class="form">
      <a-table v-model:loading="loading" :bordered="{cell:true}" :row-selection="rowSelection" :size="'small'">
        <template #columns>
          <a-table-column align="center" data-index="id" title="序号"></a-table-column>
          <a-table-column align="center" data-index="title" title="标题"></a-table-column>
          <a-table-column align="center" data-index="" title="类型"></a-table-column>
          <a-table-column align="center" data-index="" title="内容"></a-table-column>
          <a-table-column align="center" data-index="" title="创建者"></a-table-column>
          <a-table-column align="center" data-index="create_time" title="创建时间"></a-table-column>
          <a-table-column align="center" data-index="optional" title="操作">
            <template #cell="{record}" class="option">
              <a-space>
                <a-button type="primary">查看</a-button>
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


<style scoped>

.form {
  margin: 20px;
}

.top {
  display: flex;
  align-items: center;
  margin-top: 3vh;
  margin-left: 10px;

  div {
    margin-left: 10px
  }

  button {
    margin-left: 10px;
  }
}

.add {
  display: flex;
  margin: 20px;

  .add-button {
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
}

span {
  color: black;
}
</style>