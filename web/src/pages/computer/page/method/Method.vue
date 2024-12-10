<script setup>
import {getCurrentInstance, onMounted, reactive, ref,} from "vue";
import {distributionAPI, emotionAPI, pageMethodListAPI, userMethodListAPI} from "@/api/computer/method.js";
import {formatDate} from "@/utils/date.js";
import {pagesInfoListApi} from "@/api/computer/page.js";
import emotion from "@/pages/computer/page/method/data/emotionData.vue"
import Time from "@/pages/computer/page/method/data/TimeData.vue"
import ThumbsUp from "@/pages/computer/page/method/data/ThumbsUpData.vue";
import Common from "@/pages/computer/page/method/data/CommentData.vue";

//上下文
const {proxy} = getCurrentInstance();
//分页器状态
const status = reactive({
  current: 1,
  size: 10,
})
//未选中文章id
const userStatus = reactive({
  current: 1,
  size: 10,
})
//选中文章id
const pageId = ref(null)
const pageStatus = reactive({
  current: 1,
  size: 10,
  page: pageId.value
})

//设置加载
const pageLoading = ref(true);
const methodLoading = ref(true);
//存储文章用户行为数据
const emotionData = ref([])
const TimeData = ref([])
const ThumbsUpData = ref([])
const CommentData = ref([])
//存储表格数据
const pagesList = ref([])
const methodData = ref([])
//分页保存总记录数
const PagestotalRecords = ref(0)
const MethodtotalRecords = ref(0)
//文章分页
const pagesChangePage = (current) => {
  pageLoading.value = true;
  status.current = current;
  pagesInfoListApi(status).then((res) => {
    pagesList.value = res.data.records;
    PagestotalRecords.value = res.data.total;
    pageLoading.value = false;
  })
}
//表格分页
const MethodChangePage = (current) => {
  methodLoading.value = true;
  if (pageId.value === null) {
    userStatus.current = current;
    userMethodListAPI(userStatus).then((res) => {
      methodData.value = res.data.records;
      MethodtotalRecords.value = res.data.total;
      methodLoading.value = false;
    })
  } else {
    pageStatus.current = current;
    pageMethodListAPI(pageStatus).then((res) => {
      methodData.value = res.data.records;
      MethodtotalRecords.value = res.data.total;
      methodLoading.value = false;
    })
  }
}

onMounted(() => {
  pagesInfoListApi(status).then((res) => {
    pagesList.value = res.data.records;
    PagestotalRecords.value = res.data.total;
    pageLoading.value = false;
  })
  if (pageId.value === null) {
    userMethodListAPI(userStatus).then((res) => {
      methodData.value = res.data.records;
      MethodtotalRecords.value = res.data.total;
      methodLoading.value = false;
    })
  }
})

// 点击菜单项处理函数
const handleMenuClick = (item) => {
  pageId.value = item.id;
  pageStatus.page = pageId.value;
  methodLoading.value = true;
  pageMethodListAPI(pageStatus).then((res) => {
    MethodChangePage(1)
    methodData.value = res.data.records;
    MethodtotalRecords.value = res.data.total;
    methodLoading.value = false;
  })
  emotionAPI({id: pageId.value}).then((res) => {
    emotionData.value = res.data;
  })
  emotionData.value = [{
    desc: "无",
    result: "无",
    type: "无",
  }]
  distributionAPI({page: pageId.value}).then((res) => {
    TimeData.value = res.data.time;
    ThumbsUpData.value = res.data.like;
    CommentData.value = res.data.comment;
  })
  TimeData.value = [{
    min: 0,
    avg: 0,
    max: 0
  }];
  ThumbsUpData.value = [{
    total: 0,
    noLike: 0,
  }];
  CommentData.value = [{
    total: 0,
    noComment: 0,
  }];

};
</script>

<template>
  <div class="Method">
    <div class="left">
      <a-input-search :style="{width:'180px'}" placeholder="请输入文章名称"/>
      <a-spin :loading="pageLoading" class="loading">
        <a-menu class="menu">
          <!-- 动态渲染菜单项 -->
          <a-menu-item
              v-for="item in pagesList"
              :key="item.id"
              @click="handleMenuClick(item)"
          >
            {{ item.title }}
          </a-menu-item>
          <!-- 分页控件 -->
          <a-pagination
              class="pagination"
              :current="status.current"
              :total="PagestotalRecords"
              :page-size="status.size"
              @change="pagesChangePage"
          />
        </a-menu>
      </a-spin>
    </div>
    <div class="right">
      <div class="chart">
        <div class="arco-grid">
          <div class="content0">
            <div class="content">
              文章情感分析
              <emotion :emotionData="emotionData"></emotion>
            </div>
          </div>
          <div class="content1">
            <div class="content">
              用户查看文章时间
              <Time :TimeData="TimeData"></Time>
            </div>
          </div>
          <div class="content2">
            <div class="content">
              用户点赞比例
              <ThumbsUp :ThumbsUpData="ThumbsUpData"></ThumbsUp>
            </div>
          </div>
          <div class="content3">
            <div class="content">
              用户评论比例
              <Common :CommentData="CommentData"></Common>
            </div>
          </div>
        </div>
      </div>
      <div class="form">
        <a-table :bordered="false" :data="methodData" :loading="methodLoading"
                 size="small"
                 :pagination="{total: MethodtotalRecords,showJumper: true}"
                 @page-change="MethodChangePage"
        >
          <template #columns>
            <a-table-column :width="80" align="center" data-index="id" title="id"></a-table-column>
            <a-table-column :width="150" align="center" data-index="user.nickname" title="用户名称">
              <template #cell="{ record }">
                <span>{{ record.user.nickname || record.user.username }}</span>
              </template>
            </a-table-column>
            <a-table-column :width="200" align="center" data-index="startTime" title="开始时间">
              <template #cell="{record}">
                {{ formatDate(record.startTime) }}
              </template>
            </a-table-column>
            <a-table-column :width="200" align="center" data-index="endTime" title="结束时间">
              <template #cell="{record}">
                {{ formatDate(record.endTime) }}
              </template>
            </a-table-column>
            <a-table-column :width="100" align="center" data-index="isThumbsUp" title="是否点赞">
              <template #cell="{ record }">
                <icon-thumb-up-fill v-if="record.isThumbsUp" style="color: #1890ff;" />
                <icon-thumb-up-fill v-else style="color: #000000;" />
              </template>
            </a-table-column>
            <a-table-column :width="100" align="center" data-index="isCommon" title="是否评论">
              <template #cell="{ record }">
                <icon-message v-if="record.isCommon" style="color: #1890ff;" />
                <icon-message v-else style="color: #000000;" />
              </template>
            </a-table-column>
          </template>
        </a-table>
      </div>
    </div>
  </div>


</template>

<style scoped>
.Method {
  color: black;
  display: flex;
}

.left {
  padding: 10px;
  width: 200px;
  height: 80vh;
}

.pagination {
  //position: fixed;
  //bottom: 150px;
}

.loading {
  width: 100%;
  height: 70%;
}

.right {
  display: flex;
  padding: 10px;
  flex-direction: column;
  width: 80%;
}

.arco-grid {
  display: grid;
  gap: 12px;
  grid-template-columns: repeat(16, minmax(0px, 1fr));
}

.content0 {
  grid-column: span 4 / span 4;
  background: linear-gradient(rgb(242, 249, 254) 0%, rgb(230, 244, 254) 100%);
  border-radius: 10px;
}

.content1 {
  grid-column: span 4 / span 4;
  background: linear-gradient(rgb(245, 254, 242) 0%, rgb(230, 254, 238) 100%);
  border-radius: 10px;
}

.content2 {
  grid-column: span 4 / span 4;
  background: linear-gradient(rgb(242, 249, 254) 0%, rgb(230, 244, 254) 100%);
  border-radius: 10px;
}

.content3 {
  grid-column: span 4 / span 4;
  background: linear-gradient(rgb(247, 247, 255) 0%, rgb(236, 236, 255) 100%);
  border-radius: 10px;
}

.content {
  height: 150px;
  padding-top: 10px;
  border-radius: 10px;

  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  }
}

.chart {
  height: 180px;
}

.form {

}

</style>