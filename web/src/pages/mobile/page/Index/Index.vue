<script setup>
import {ref} from "vue"
import Icon from "@/components/global/Icon/index.vue"
import {onMounted} from "vue"
import {homePageListApi} from "@/api/appPages.js";
import {formatDate} from "@/utils/date.js";
import {router} from "@/router/index.js";

const pageList = ref([])
const loading = ref(false);
const getPage=()=>{
  homePageListApi().then((res)=>{
    pageList.value = res.data;
  }).then(()=>{
    loading.value = false;
  })
}
const handleToDetail=(id)=>{
  router.push({name:"m-page-detail",query:{page:id}})
}
const onRefresh = () => {
    getPage()
};
onMounted(()=>{
  getPage()
})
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
<!--        <div class="topic">-->
<!--          <span>话题</span>-->
<!--          <div class="topic-item"></div>-->
<!--        </div>-->
        <div class="content">
          <span>内容</span>
          <div class="content-item"></div>
        </div>
      </div>

    <div class="page-list" v-if="pageList.length > 0">
        <div class="page-content">
          <div class="page-item" @click="handleToDetail(item.id)" v-for="(item,index) in pageList" :key="index">
            <div class="header">
              <div class="user-detail">
                <img :src="item.user.avatar" alt="avatar" class="avatar"/>
                <span class="nickname">{{item.user.name}}</span>
              </div>
              <div class="tag">
                #{{item.topic}}
              </div>
            </div>
            <div class="body">
                <van-text-ellipsis :content="item.content" :rows="3"></van-text-ellipsis>
            </div>
            <div class="footer">
              <div class="item date">
                <span>{{item.updateTime==null?formatDate(item.createTime):formatDate(item.updateTime)}}</span>
              </div>
              <div class="item">
                <Icon :size="20" name="mobile-message"></Icon>
                <span>{{item.commonNum}}</span>
              </div>
              <div class="item">
                <Icon :size="20" name="mobile-thumbsup"></Icon>
                <span>{{item.thumbsUpNum }}</span>
              </div>
            </div>
          </div>
        </div>
    </div>
      <van-skeleton v-for="item in 5" v-else title avatar :row="3" />
      <van-back-top right="5vw" bottom="10vh"></van-back-top>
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
  line-height:18px;
  font-size:14px;
  height:100%;

  .swipe-container{
    height: 150px;
    width: calc( 100% - 20px);
    padding: 10px 10px;
    .swipe-item {
      height: 150px;
      text-align:center;
      border-radius: 10px;
    }
  }

  .page-recommend{
    //height: 100px;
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
        max-height: 160px;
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
            span{
              padding:0 10px;
            }
          }
          .date{
            width:100%;
            text-align: left;
          }
        }
      }
    }
  }
}
</style>