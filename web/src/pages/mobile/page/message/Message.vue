<script setup>

import {ref, onMounted} from "vue";
import {formatDate} from "@/utils/date.js";
import MessageImg from "@/assets/images/mobile/mess.svg"
import NotifyImg from "@/assets/images/mobile/noti.svg"
import {myMessageListAPI, getLatestAnnouncementsAPI} from "@/api/appMessage.js"
import {showToast, showConfirmDialog} from 'vant'

const messageList = ref([])
const announcementList = ref([])
const loading = ref(false)

// 获取消息列表
const fetchMessages = async () => {
  try {
    const res = await myMessageListAPI()
    if (res.code === 200 && res.data) {
      messageList.value = res.data
    }
  } catch (err) {
    console.error('获取消息失败:', err)
  }
}

// 获取通知公告列表
const fetchAnnouncements = async () => {
  try {
    const res = await getLatestAnnouncementsAPI(10)
    if (res.code === 200 && res.data) {
      announcementList.value = res.data || []
    }
  } catch (err) {
    console.error('获取通知公告失败:', err)
  }
}

// 标记为已读
const handleRead = (item, type) => {
  showToast('已标记为已读')
  // TODO: 调用后端API标记已读
}

// 删除消息/通知
const handleDelete = async (item, type) => {
  showConfirmDialog({
    title: '确认删除',
    message: `确定要删除这条${type === 'announcement' ? '通知' : '消息'}吗？`,
  }).then(() => {
    showToast('删除成功')
    // TODO: 调用后端API删除
    if (type === 'announcement') {
      fetchAnnouncements()
    } else {
      fetchMessages()
    }
  }).catch(() => {
    // 取消删除
  })
}

onMounted(() => {
  loading.value = true
  Promise.all([fetchMessages(), fetchAnnouncements()])
    .finally(() => {
      loading.value = false
    })
})
</script>

<template>
  <div class="message-container">
    <!-- 系统通知公告（从后端获取） -->
    <van-swipe-cell 
      v-for="(item, index) in announcementList" 
      :key="'announce-' + item.id" 
      style="width: calc(100% + 1px);"
    >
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
            <span class="title">{{ item.type === 'NOTICE' ? '系统通知' : '系统公告' }}</span>
            <span class="datetime">{{ formatDate(item.createTime) }}</span>
          </div>
          <div class="content">
            <div class="text">
              {{ item.title }}: {{ item.content }}
            </div>
            <span class="tag"></span>
          </div>
        </div>
      </div>
      <template #right>
        <van-button square style="height: 100%" type="primary" @click="handleRead(item, 'announcement')">已读</van-button>
        <van-button square style="height: 100%" type="danger" @click="handleDelete(item, 'announcement')">删除</van-button>
      </template>
    </van-swipe-cell>

    <!-- 用户消息列表（从后端获取） -->
    <van-swipe-cell 
      v-for="(item, index) in messageList" 
      :key="'msg-' + item.id" 
      style="width: calc(100% + 1px);"
    >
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
            <span class="title">{{ item.title || '系统消息' }}</span>
            <span class="datetime">{{ formatDate(item.createTime) }}</span>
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
        <van-button square style="height: 100%" type="primary" @click="handleRead(item, 'message')">已读</van-button>
        <van-button square style="height: 100%" type="danger" @click="handleDelete(item, 'message')">删除</van-button>
      </template>
    </van-swipe-cell>

    <!-- 空状态提示 -->
    <van-empty 
      v-if="!loading && announcementList.length === 0 && messageList.length === 0"
      description="暂无消息通知" 
    />

    <!-- 加载状态 -->
    <van-loading v-if="loading" type="spinner" size="24px" style="margin: 20px auto; display: block;">
      加载中...
    </van-loading>
  </div>
</template>

<style scoped lang="scss">
.message-container {
  width: 100%;
  margin: 10px 0;
  border-radius: 10px;
  overflow: hidden;
  min-height: calc(100vh - 110px);
  background: var(--color-fill-1);
  padding: 10px;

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
          font-size: 12px;
        }

        .title {
          font-size: 14px;
          font-weight: 500;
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
          font-size: 13px;
        }

        .tag {
          width: 30px;
          text-align: right;
          color: var(--color-neutral-4);
          font-size: 12px;
        }
      }
    }
  }

  :deep(.van-swipe-cell) {
    margin-bottom: 8px;
    border-radius: 8px;
    overflow: hidden;
  }
}
</style>
