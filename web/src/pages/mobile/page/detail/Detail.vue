<script setup>
import {ref, onMounted} from "vue";
import Icon from "@/components/global/Icon/index.vue";
import {pageDetailApi} from "@/api/appPages.js";
import {useRoute} from "vue-router";
import {formatDate} from "@/utils/date.js";
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";

const page = ref({
  id: 0,
  userUid: null,
  title: null,
  content: null,
  commonNum: 0,
  thumbsUpNum: 0,
  updateTime: null,
  createTime: null,
  user: {
    name: null,
    avatar: null
  },
  topic: null,
  type: null
})
const route = useRoute()
const id = ref()
onMounted(() => {
  id.value = route.query.page;
  pageDetailApi({id: id.value}).then(res => {
    page.value=res.data
  })
})
</script>

<template>
  <BackStatusBar class="status-bar" title="详情"></BackStatusBar>
  <div class="detail-container">
    <div class="user-detail">
        <img :src="page.user.avatar" alt="avatar" class="avatar"/>
        <span class="nickname">{{ page.user.name }}</span>
    </div>
  <div class="detail">
    <div class="body">
      <div class="tag">
        #{{ page.topic }}
      </div>
      <div class="content">
        {{ page.content }}
      </div>
    </div>
    <div class="footer">
      <div class="item date">
        <span>{{ page.updateTime == null ? formatDate(page.createTime) : formatDate(page.updateTime) }}</span>
      </div>
      <div class="item">
        <Icon :size="20" name="mobile-message"></Icon>
        <span>{{ page.commonNum }}</span>
      </div>
      <div class="item">
        <Icon :size="20" name="mobile-thumbsup"></Icon>
        <span>{{ page.thumbsUpNum }}</span>
      </div>
    </div>
  </div>
  </div>
</template>

<style scoped lang="scss">
.detail-container {
  min-height: calc(100vh - 50px);
  padding: 10px;
  background: var(--color-fill-1);

  .user-detail{
    border-radius: 10px;
    margin-top: 20px;
    padding: 20px 0;
    display: flex;
    align-items: center;

    .avatar {
      width: 60px;
      height: 60px;
      border-radius: 50%;
    }

    .nickname {
      margin-left: 10px;
      display: inline-block;
      line-height: 30px;
      vertical-align: middle;
      font-size: 14px;
    }
  }
  .detail {
    width: 100%;
    max-height: 160px;
    background: var(--color-bg-5);
    border-radius: 10px;
    margin-bottom: 10px;

    .header {
      height: 40px;
      padding: 10px 10px 0 10px;
      display: flex;
      justify-content: space-between;

      .tag {
        max-width: 100px;
        margin: 5px 0;
        height: 20px;
        border-radius: 20px;
        background: rgb(var(--arcoblue-6));
        padding: 5px 10px;
        color: #fff;
        line-height: 20px;
        text-align: center;
        overflow: hidden;
        text-overflow: ellipsis;
      }
    }

    .body {
      margin: 10px;
      width: calc(100% - 20px);

      .content {
        width: 100%;
        max-height: 50px;
        word-break: break-all;
        overflow: hidden;
        text-overflow: ellipsis;
        text-indent: 2em;
      }
    }

    .footer {
      display: flex;
      justify-content: end;
      align-items: center;
      margin-top: 10px;
      height: 30px;

      .item {
        margin-right: 20px;
        display: flex;
        align-items: center;

        span {
          padding: 0 10px;
        }
      }

      .date {
        width: 100%;
        text-align: left;
      }
    }
  }
}

</style>