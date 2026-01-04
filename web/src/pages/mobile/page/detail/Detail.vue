<script setup>
import {ref, onMounted, onUnmounted, reactive, useTemplateRef} from "vue";
import Icon from "@/components/global/Icon/index.vue";
import {pageDetailApi} from "@/api/appPages.js";
import {useRoute} from "vue-router";
import {formatDate} from "@/utils/date.js";
import BackStatusBar from "@/pages/mobile/page/components/BackStatusBar.vue";
import {Input} from "@/components/mobile/components"
import {addCommonApi, commonPageListApi,} from "@/api/appComments.js";
import {Message} from "@arco-design/web-vue";
import {pageMethodAPI} from "@/api/computer/page.js";
import {appThumbsUpAPI} from "@/api/computer/common.js";
import defaultAvatar from "@/assets/images/computer/avatar.png";

const commentRef = ref(null)
const route = useRoute()
const id = ref()
const commonList = ref(null)
const commonValue = ref("")
const placeholder = ref("评论")
const commentContainer = useTemplateRef("comment-container")
const container = useTemplateRef("page")

/**
 * 页面行为状态
 */
const pageMethodStatus = reactive({
  startTime: 0,
  endTime: 0,
  isCommon: false,
  isThumbsUp: false,
  id: 0
})
/**
 *评论相关状态
 */
const commentStatus = ref({
  pageId: 0,
  userUid: null,
  parent: null,
  content: "",
  forUser: null
})
/**
 * 文章详情
 */
const page = ref({
  id: 0,
  userUid: null,
  title: null,
  content: null,
  commonNum: 0,
  thumbsUpNum: 0,
  updateTime: null,
  createTime: null,
  isThumbsUp: false,
  user: {
    name: null,
    avatar: null
  },
  topic: null,
  type: null
})
/**
 * 点击事件
 */
const handleClick = (event) => {
  if (commentContainer.value && !commentContainer.value.contains(event.target)) {
    commentStatus.value = {
      pageId: 0,
      userUid: null,
      parent: null,
      content: "",
      forUser: null
    }
    console.log(commentStatus.value)
    placeholder.value = "评论"
  }
}
/**
 * 提交评论
 */
const handleSubmit = () => {
  let data = {
    content: commonValue.value,
    pageId: id.value,
    forUser: commentStatus.value.forUser,
    parent: commentStatus.value.parent,
  }
  if (commonValue.value !== "") {
    addCommonApi(data).then(res => {
      if (res.code === 200) {
        Message.success(res.msg)
        commonValue.value = "";
        pageMethodStatus.isCommon = true
        commonPageListApi({id: id.value}).then(res => {
          commonList.value = res.data
        })
        commentStatus.value = {
          pageId: 0,
          userUid: null,
          parent: null,
          content: "",
          forUser: null
        }
        placeholder.value = "评论"
      } else {
        Message.warning(res.msg)
      }
    })
  } else {
    Message.warning("请输入内容")
  }
}
/**
 * 点击触发评论
 * @param uid
 * @param data
 * @param flag
 */
const handleToComments = (data, flag) => {
  commentStatus.value.parent = data.id
  commentRef.value.focus()
  commentStatus.value.forUser = data.user.uid;
  placeholder.value = "回复" + data.user.username
}

const handleThumbsUp = (type) => {
  let data = {
    id: route.query.page,
    type: type
  }
  appThumbsUpAPI(data).then(res => {
    if (res.code === 200) {
      if (res.data) {
        pageMethodStatus.isThumbsUp = true
        page.thumbsUpNum += 1
      } else {
        pageMethodStatus.isThumbsUp = false
        page.thumbsUpNum -= 1
      }
    }
  }).catch(() => {

  })
}

onMounted(() => {
  pageMethodStatus.startTime = new Date().getTime()
  id.value = route.query.page
  pageMethodStatus.id = route.query.page
  /**
   * 文章详情
   */
  pageDetailApi({id: id.value}).then(res => {
    page.value = res.data
  })
  /**
   * 获取文章评论列表
   */
  commonPageListApi({id: id.value}).then(res => {
    commonList.value = res.data
  })
})
onUnmounted(() => {
  pageMethodStatus.endTime = new Date().getTime()
  pageMethodAPI(pageMethodStatus).then(res => {
    console.log(res)
  })
})
onMounted(() => {
  document.addEventListener('click', handleClick);
});

onUnmounted(() => {
  document.removeEventListener('click', handleClick);
});
</script>

<template>
  <div id="detail" @click="handleClick">
    <BackStatusBar class="status-bar" title="详情"></BackStatusBar>
    <div class="detail-container">
      <div class="user-detail">
        <img :src="page.user.avatar || defaultAvatar" @error="(e) => e.target.src = defaultAvatar" alt="avatar" class="avatar"/>
        <span class="nickname">{{ page.user.name }}</span>
      </div>
      <div class="body">
        <div class="content">
          {{ page.content }}
        </div>
      </div>
      <div class="footer">
        <div class="item date">
          <span>发布于: {{ page.updateTime == null ? formatDate(page.createTime) : formatDate(page.updateTime) }}</span>
        </div>
        <div class="item">
          <Icon :size="20" name="mobile-message"></Icon>
          <span>{{ page.commonNum }}</span>
        </div>
        <div class="item">
          <Icon @click="handleThumbsUp('page')" :class="page.isThumbsUp?'active':''" :size="20"
                name="mobile-thumbsup"></Icon>
          <span>{{ page.thumbsUpNum }}</span>
        </div>
      </div>
      <div class="common-container" ref="comment-container">
        <div class="comments" v-for="(item,index) in commonList" :key="index">
          <div class="common-item" @click="handleToComments(item,false)">
            <div class="user-info">
              <img :src="item.user.avatar || defaultAvatar" @error="(e) => e.target.src = defaultAvatar" alt="avatar" class="avatar"/>
            </div>
            <div class="content">
              <div class="top">
                <div class="nickname">{{ item.user.username }}
                  <div class="tips" v-if="item.forUser!=null">回复</div>
                  <div class="name" v-if="item.forUser!=null">{{ item.forUser.username }}</div>
                </div>
                <div class="time">{{
                    item.updateTime == null ? formatDate(item.createTime) : formatDate(item.updateTime)
                  }}
                </div>
              </div>
              <div>{{ item.content }}</div>
            </div>
          </div>
          <div class="common-item item-coll" v-for="(it,index) in item.children" :key="index"
               @click="handleToComments(it,true)">
            <div class="user-info">
              <img :src="it.user.avatar || defaultAvatar" @error="(e) => e.target.src = defaultAvatar" alt="avatar" class="avatar"/>
            </div>
            <div class="content">
              <div class="top">
                <div class="nickname">{{ it.user.username }}
                  <div class="tips" v-if="it.forUser!=null">回复</div>
                  <div class="name" v-if="it.forUser!=null">{{ it.forUser.username }}</div>
                </div>
                <div class="time">{{
                    it.updateTime == null ? formatDate(it.createTime) : formatDate(it.updateTime)
                  }}
                </div>
              </div>
              <div>{{ item.content }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="common-input">
      <Input ref="commentRef" v-model:value="commonValue" :placeholder="placeholder"/>
      <van-button class="submit-btn" type="primary" @click="handleSubmit">发布</van-button>
    </div>
  </div>
</template>

<style scoped lang="scss">
.detail-container {
  position: relative;
  height: calc(100vh - 110px);
  padding: 10px 10px 0 10px;
  top: 0;
  bottom: 60px;
  overflow-y: scroll;
  background: var(--color-fill-1);

  .user-detail {
    margin: 20px 20px 10px 20px;
    border-radius: 10px;
    display: flex;
    align-items: center;

    .avatar {
      width: 40px;
      height: 40px;
      border-radius: 50%;
    }

    .nickname {
      margin-left: 10px;
      display: inline-block;
      line-height: 30px;
      vertical-align: middle;
      font-size: 16px;
      font-weight: 600;
    }
  }

  .body {
    margin: 10px;
    padding: 10px;
    width: calc(100% - 40px);
    background: var(--color-bg-1);

    .content {
      width: 100%;
      min-height: 50px;
      word-break: break-all;
      overflow: hidden;
      text-overflow: ellipsis;
      text-indent: 2em;
      line-height: 20px;
      font-size: 14px;
    }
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

.common-container {
  width: 100%;

  .item-coll {
    padding-left: 30px;
  }

  .common-item {
    display: flex;
    justify-content: start;
    align-items: center;
    min-height: 70px;

    .user-info {
      border-radius: 10px;
      padding: 10px 10px;
      display: flex;
      align-items: center;

      .avatar {
        width: 30px;
        height: 30px;
        border-radius: 50%;
      }
    }

    .content {
      width: 100%;

      .top {
        width: 100%;
        display: flex;
        flex-direction: row;
        justify-content: space-between;

        .nickname {
          display: flex;
          flex-direction: row;
          margin-left: 10px;
          line-height: 30px;
          vertical-align: middle;
          font-size: 14px;
          font-weight: 600;
          color: var(--color-neutral-8);

          .tips {
            margin-left: 12px;
            color: var(--color-neutral-6);
          }

          .name {
            margin-left: 12px;
            color: var(--color-neutral-8);
          }
        }

        .time {
          padding: 8px;
          color: var(--color-neutral-4);
        }
      }
    }
  }
}

.common-input {
  background: var(--color-bg-1);
  height: 30px;
  width: calc(100% - 20px);
  padding: 10px;
  position: fixed;
  bottom: 0;
  left: 0;
  display: flex;
  align-items: center;

  .submit-btn {
    width: 100px;
    height: 35px;
    margin: 0 10px;
  }
}

.active {
  color: rgb(var(--primary-6));
}
</style>