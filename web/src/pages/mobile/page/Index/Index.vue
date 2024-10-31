<script setup>
import {ref} from "vue"
import Icon from "@/components/global/Icon/index.vue"
import {showToast} from "vant";

const pageList = ref([{
  id: "",
  title: "",
  content: ""
}, {
  id: "",
  title: "",
  content: ""
}])
const loading = ref(false);
const onRefresh = () => {
  setTimeout(() => {
    showToast('刷新成功');
    loading.value = false;
  }, 1000);
};
</script>

<template>
  <div class="home-container">
    <van-pull-refresh v-model="loading" @refresh="onRefresh" lazy-render>
    <div class="swipe-container">
      <van-swipe class="my-swipe" :autoplay="5000" indicator-color="white">
        <van-swipe-item class="swipe-item">1</van-swipe-item>
        <van-swipe-item class="swipe-item">2</van-swipe-item>
        <van-swipe-item class="swipe-item">3</van-swipe-item>
        <van-swipe-item class="swipe-item">4</van-swipe-item>
      </van-swipe>
    </div>
      <div class="page-recommend">
        <h5>为您推荐</h5>
        <div class="topic">
          <span>话题</span>
          <div class="topic-item"></div>
        </div>
        <div class="content">
          <span>内容</span>
          <div class="content-item"></div>
        </div>
      </div>
    <div class="page-list">
        <div class="page-content">
          <div class="page-item" v-for="(item,index) in pageList">
            <div class="header">
              <div class="user-detail">
                <img src="@/assets/images/computer/desktop.png" alt="avatar" class="avatar"/>
                <span class="nickname">昵称</span>
              </div>
              <div class="tag">
                #分享
              </div>
            </div>
            <div class="body">
              <div class="content">
                xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
              </div>
            </div>
            <div class="footer">
              <div class="item">
                <Icon :width="20" :height="20" name="mobile-message"></Icon>
              </div>
              <div class="item">
                <Icon :width="20" :height="20" name="mobile-thumbsup"></Icon>
              </div>
            </div>
          </div>
        </div>
    </div>
    </van-pull-refresh>
  </div>
</template>

<style scoped lang="scss">
.home-container {
  h5 {
    display: block;
    margin-block-start: 0;
    margin-block-end: 0;
    margin-inline-start: 0;
    margin-inline-end: 0;
    font-weight: bold;
    unicode-bidi: isolate;
  }

  .swipe-container{
    height: 150px;
    width: calc( 100% - 20px);
    padding: 10px 10px;
    .swipe-item {
      height: 150px;
      background: black;
      border-radius: 10px;
    }
  }

  .page-recommend{
    height: 100px;
    width: calc( 100% - 20px);
    margin: 10px 10px;
    h5{
      font-size: 14px;
      font-weight: 500;
    }
    .topic{
      margin-top: 10px;
      height: 30px;
      display: flex;
    }
    .content{
      margin-top: 10px;
      height: 30px;
      display: flex;
    }
  }

  .page-list {
    min-height:60vh;
    .page-content {
      margin: 10px;
      min-height:60vh;

      .page-item {
        width: 100%;
        height: 160px;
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
              font-size: 14px;
            }
          }

          .tag {
            width: 50px;
            margin: 5px 0;
            height: 20px;
            border-radius: 20px;
            background: rgb(var(--arcoblue-6));
            padding: 5px 10px;
            color: #fff;
            line-height: 20px;
            text-align: center;
          }
        }

        .body {
          margin: 10px;
          width: calc(100% - 20px);

          .content {
            width: 100%;
            height: 50px;
            word-break: break-all;
            overflow: hidden;
            text-overflow: ellipsis;
            text-indent: 2em;
          }
        }

        .footer {
          display: flex;
          justify-content: end;
          margin-top: 10px;
          height: 30px;

          .item {
            margin-right: 20px;
          }
        }
      }
    }
  }
}
</style>