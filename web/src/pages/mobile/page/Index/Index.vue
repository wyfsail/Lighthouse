<script setup>
import {ref} from "vue"
import Icon from "@/components/global/Icon/index.vue"
import {onMounted} from "vue"
import {homePageListApi} from "@/api/appPages.js";
import {formatDate} from "@/utils/date.js";
import {router} from "@/router/index.js";
import {cityInfo} from "@/api/ai.js";
import defaultAvatar from "@/assets/images/computer/avatar.png";

const pageList = ref([])
const cityInfos = ref({
  "city": "蒙自市",
  "condition": "晴",
  "date": "12月3日周二",
  "img": "https://s.coze.cn/t/CrRP737ETvUNsbEi/",
  "poetry": "晴日高悬暖蒙自，微风轻拂岁月诗。\n晨露未消寒意在，暖阳相伴心亦知。",
  "temp_high": "23",
  "temp_low": "10"
})
const load = ref(false)
const loading = ref(false);
const getPage = () => {
  homePageListApi().then((res) => {
    pageList.value = res.data;
  }).then(() => {
    loading.value = false;
  })
}
const handleToDetail = (id) => {
  router.push({name: "m-page-detail", query: {page: id}})
}
const handleToEditor = () => {
  router.push("/m/page/editor")
}
const handleToScan = () => {
  router.push("/m/page/scan")
}
const onRefresh = () => {
  getPage()
};
onMounted(() => {
  getPage()
  load.value = false
  cityInfo().then(res => {
    cityInfos.value = res.data
    load.value = true
  })
})
</script>

<template>
  <div class="home-container">
    <van-pull-refresh v-model="loading" @refresh="onRefresh" lazy-render>
      <div v-if="load" class="swipe-container">
        <div class="scan-btn-top" @click="handleToScan">
            <van-icon name="scan" size="24" color="#fff" />
        </div>
        <van-image width="100%" height="200px" :src="cityInfos.img">
          <template v-slot:loading>
            <van-loading type="spinner" size="20"/>
          </template>
        </van-image>
        <div class="info">
          <span class="city">{{ cityInfos.city }}</span>
          <span class="date">{{ cityInfos.date }}</span>
          <span class="temp">{{ cityInfos.temp_low }}℃ - {{ cityInfos.temp_high }}℃</span>
        </div>
        <div class="text">{{ cityInfos.poetry }}</div>
      </div>
      <div class="ai-text" v-if="!load">
        <div id="loading-text">获取信息中...
          <p class="tips">正在根据你的网络位置获取信息</p>
        </div>
      </div>
      <div class="page-recommend">
        <!--        <h5>为您推荐</h5>-->
        <!--        <div class="topic">-->
        <!--          <span>话题</span>-->
        <!--          <div class="topic-item"></div>-->
        <!--        </div>-->
        <!--        <div class="content">-->
        <!--          <span>内容</span>-->
        <!--          <div class="content-item"></div>-->
        <!--        </div>-->
      </div>

      <div class="page-list" v-if="pageList.length > 0">
        <div class="page-content">
          <div class="page-item" @click="handleToDetail(item.id)" v-for="(item,index) in pageList" :key="index">
            <div class="header">
              <div class="user-detail">
                <img :src="item.user.avatar || defaultAvatar" @error="(e) => e.target.src = defaultAvatar" alt="avatar" class="avatar"/>
                <span class="nickname">{{ item.user.name }}</span>
              </div>
              <div class="tag" v-if="item.topic!==null||item.topic!==''">
                #{{ item.topic }}
              </div>
            </div>
            <div class="body">
              <van-text-ellipsis :content="item.content" :rows="3"></van-text-ellipsis>
            </div>
            <div class="footer">
              <div class="item date">
                <span>{{ item.updateTime == null ? formatDate(item.createTime) : formatDate(item.updateTime) }}</span>
              </div>
              <div class="item">
                <Icon :size="20" name="mobile-message"></Icon>
                <span>{{ item.commonNum }}</span>
              </div>
              <div class="item">
                <Icon :size="20" name="mobile-thumbsup"></Icon>
                <span>{{ item.thumbsUpNum }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
      <van-skeleton v-for="item in 5" v-else title avatar :row="3"/>
      <van-back-top right="5vw" bottom="10vh"></van-back-top>
      
      <!-- 悬浮发布按钮 -->
      <div class="publish-btn" @click="handleToEditor">
        <van-icon name="plus" size="24" color="#fff" />
      </div>
    </van-pull-refresh>
  </div>
</template>

<style scoped lang="scss">
.home-container {
  .publish-btn {
    position: fixed;
    right: 5vw;
    bottom: 18vh;
    width: 50px;
    height: 50px;
    background: linear-gradient(135deg, #7F7FD5 0%, #86A8E7 50%, #91EAE4 100%);
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    box-shadow: 0 4px 12px rgba(0,0,0,0.2);
    z-index: 990;
    cursor: pointer;
    transition: all 0.3s;

    &:active {
      transform: scale(0.9);
      box-shadow: 0 2px 6px rgba(0,0,0,0.1);
    }
  }

  h5 {
    display: block;
    margin-block-start: 0;
    margin-block-end: 0;
    margin-inline-start: 0;
    margin-inline-end: 0;
    font-weight: bold;
    unicode-bidi: isolate;
  }

  line-height: 18px;
  font-size: 14px;
  height: 100%;

  .swipe-container {
    height: 270px;
    width: calc(100% - 20px);
    padding: 10px 10px;
    background: #fff;
    position: relative; // 确保定位基准

    .scan-btn-top {
        position: absolute;
        top: 20px;
        right: 20px;
        z-index: 100;
        background: rgba(0,0,0,0.3);
        width: 36px;
        height: 36px;
        border-radius: 50%;
        display: flex;
        justify-content: center;
        align-items: center;
        backdrop-filter: blur(4px);
    }

    .info {
      line-height: 30px;
      text-align: center;

      .city {
        font-size: 22px;
      }

      .date {
        font-size: 18px;
        margin-left: 20px;
        color: var(--color-neutral-8);
      }

      .temp {
        font-size: 18px;
        margin-left: 20px;
        color: var(--color-neutral-6);
      }
    }

    .text {
      text-indent: 2em;
    }
  }

  .page-recommend {
    //height: 100px;
    width: calc(100% - 20px);
    margin: 10px 10px;

    h5 {
      font-size: 14px;
      font-weight: 500;
    }

    .topic {
      margin-top: 10px;
      height: 30px;
      display: flex;
    }

    .content {
      margin-top: 10px;
      height: 30px;
      display: flex;
    }
  }

  .page-list {
    min-height: 60vh;

    .page-content {
      margin: 10px;
      padding-bottom: 10px;
      min-height: 60vh;

      .page-item {
        width: 100%;
        max-height: 180px;
        background: var(--color-bg-5);
        border-radius: 10px;
        margin-bottom: 10px;

        .header {
          height: 40px;
          padding: 10px 10px 0 10px;
          display: flex;
          justify-content: space-between;

          .user-detail {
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
              font-weight: 550;
            }
          }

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
  }
}

.ai-text {
  margin-top: 10px;

  p {
    margin-block-start: 0;
    margin-block-end: 0;
  }

  #loading-text {
    p {
      font-size: 10px;
    }
  }

  .ai-content {
    padding: 10px;
    border-radius: 10px;
    background: #ffffff;
    text-indent: 2em;

    .insert {
      position: relative;
      right: 0;
      bottom: 0;
      text-align: right;
      color: rgb(var(--primary-6));
    }
  }
}

@keyframes text-load {
  0% {
    background-position: 0 0;
  }
  100% {
    background-position: -100% 0;
  }
}

#loading-text {
  padding: 20px;
  font-size: 16px;
  background-image: linear-gradient(to right, #A9AEB8, #A9AEB8, black);
  background-clip: text;
  -webkit-background-clip: text;
  background-size: 200% 100%;
  color: transparent;
  animation: text-load 3s infinite linear;
  text-align: center;
}
</style>