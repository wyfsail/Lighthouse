<script setup>
import {ref, onMounted} from "vue"

import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {myPageApi} from "@/api/appPages.js";
import {formatDate} from "@/utils/date.js";
import Icon from "@/components/global/Icon/index.vue";
import {router} from "@/router/index.js";

const pageList = ref()
const toDetail = (data) => {
  router.push({name: 'm-page-detail', query: {page: data}});
}
onMounted(() => {
  myPageApi().then(res => {
    console.log(res)
    pageList.value = res.data
  })
})
</script>

<template>
  <div class="my-page-container">
    <div class="page-list">
      <div class="item" v-for="(item,index) in pageList" :key="index" @click="toDetail(item.id)">
        <div class="top">
          <span class="title">{{ item.title }}</span>
          <span class="time">{{ formatDate(item.createTime) }}</span>
        </div>
        <van-text-ellipsis :content="item.content" :rows="3"/>
        <div class="footer">
          <div class="icon">
            <Icon :size="20" name="mobile-message"></Icon>
            <span>{{ item.commonNum }}</span>
          </div>
          <div class="icon">
            <Icon :size="20" name="mobile-thumbsup"></Icon>
            <span>{{ item.thumbsUpNum }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.my-page-container {
  background: var(--color-fill-1);
  width: 100%;
  min-height: 100vh;
  padding-top: 10px;

  .page-list {
    margin: 10px 10px;

    .item {
      padding: 10px;
      background-color: #fff;
      border-radius: 10px;
      margin-bottom: 10px;

      .top {
        width: 100%;
        display: flex;
        justify-content: space-between;

        .title {
          text-align: left;
        }

        .time {
          text-align: right;
        }
      }

      .footer {
        display: flex;
        justify-content: end;

        .icon {
          margin-right: 10px;
          text-align: center;
          line-height: 20px;
          display: flex;
          align-items: center;
          color: var(--arco-primary-1);

          span {
            height: 20px;
          }
        }
      }
    }
  }
}
</style>