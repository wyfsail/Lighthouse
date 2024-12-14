<script setup>

import {ref} from "vue";
import {formatDate} from "@/utils/date.js";
import MessageImg from "@/assets/images/mobile/mess.svg"
import NotifyImg from "@/assets/images/mobile/noti.svg"

const messageList = ref([])
</script>

<template>
  <div class="message-container">
    <van-swipe-cell style="width: calc(100% + 1px);">
      <div class="message">
        <div class="avatar">
          <van-image
              round
              fit="cover"
              width="30px"
              height="30px"
              :src="NotifyImg"
          />
        </div>
        <div class="right">
          <div class="info">
            <span class="title">系统公告</span>
            <span class="datetime">2024年12月15日</span>
          </div>
          <div class="content">
            <div class="text">
              系统于2024年12月15日正式上线运行
            </div>
            <span class="tag"></span>
          </div>
        </div>
      </div>
      <template #right>
        <van-button square style="height: 100%" type="primary">已读</van-button>
        <van-button square style="height: 100%" type="danger">删除</van-button>
      </template>
    </van-swipe-cell>

    <van-swipe-cell style="width: calc(100% + 1px);">
      <div class="message">
        <div class="avatar">
          <van-image
              round
              fit="cover"
              width="30px"
              height="30px"
              :src="MessageImg"
          />
        </div>
        <div class="right">
          <div class="info">
            <span class="title">系统消息</span>
            <span class="datetime"></span>
          </div>
          <div class="content">
            <div class="text">
              用户注册成功!
            </div>
            <span class="tag"></span>
          </div>
        </div>
      </div>
      <template #right>
        <van-button square style="height: 100%" type="primary">已读</van-button>
        <van-button square style="height: 100%" type="danger">删除</van-button>
      </template>
    </van-swipe-cell>

    <van-swipe-cell v-for="(item,index) in messageList" :key="index" style="width: calc(100% + 1px);">
      <div class="message">
        <div class="avatar">
          <van-image
              round
              fit="cover"
              width="30px"
              height="30px"
              src="NotifyImg"
          />
        </div>
        <div class="right">
          <div class="info">
            <span class="title">{{ item.title }}</span>
            <span class="datetime">{{ formatDate(item.time) }}</span>
          </div>
          <div class="content">
            <div class="text">
              {{ item.content }}
            </div>
            <span class="tag">{{ item.isRead ? '已读' : '未读' }}</span>
          </div>
        </div>
      </div>
      <template #right>
        <van-button square style="height: 100%" type="primary">已读</van-button>
        <van-button square style="height: 100%" type="danger">删除</van-button>
      </template>
    </van-swipe-cell>
  </div>
</template>

<style scoped lang="scss">
.message-container {
  width: 100%;
  margin: 10px 0;
  border-radius: 10px;
  overflow: hidden;

  &:first-child {
    border-top: none;
    border-radius: 10px;
  }

  &:last-child {
    border-bottom: none;
  }

  .message {
    overflow: hidden;
    min-height: 50px;
    line-height: 25px;
    width: calc(100% - 20px);
    background: var(--color-bg-1);
    padding: 10px;
    border-bottom: 1px solid var(--color-border-1);
    display: flex;

    .avatar {
      margin: 0 10px;
      width: 40px;
      height: 50px;
      display: flex;
      align-items: center;
    }

    .right {
      width: 100%;
      overflow: hidden;

      .info {
        display: flex;
        justify-content: space-between;
        text-align: right;

        .datetime {
          color: var(--color-neutral-6);
        }

        .title {
          font-size: 14px;
        }
      }

      .content {
        width: 100%;
        margin-block-start: 0;
        margin-block-end: 0;
        display: flex;

        .text {
          width: calc(100% - 50px);
          margin-right: 10px;
          overflow: hidden;
          white-space: nowrap;
          text-overflow: ellipsis;
          color: var(--color-neutral-8);
        }

        .tag {
          width: 30px;
          text-align: right;
          color: var(--color-neutral-4);
        }
      }
    }
  }
}
</style>