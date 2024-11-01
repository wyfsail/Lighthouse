<script setup>
import Icon from "@/components/global/Icon/index.vue"
import {router} from "@/router/index.js";
const handleToSetting=()=>{
  router.push("/m/setting")
}
</script>

<template>
<div class="me-container">
<!--  <div class="tips">-->
<!--    <span></span>-->
<!--  </div>-->
  <div class="me-detail">
    <div class="detail">
      <div class="avatar">
        <img alt="" src="" class="img"/>
      </div>
      <div class="info">
        <p>昵称</p>
        <p>uid:12345</p>
      </div>
    </div>
  </div>
  <div class="grid-container">
    <div class="grid-item">
      <Icon class="icon" name="mobile-message"></Icon>
      <span>发表</span>
    </div>
    <div class="grid-item">
      <Icon class="icon" name="mobile-message"></Icon>
      <span>评论</span>
    </div>
    <div class="grid-item">
      <Icon class="icon" name="mobile-message"></Icon>
      <span>关注</span>
    </div>
    <div class="grid-item">
      <Icon class="icon" name="mobile-message"></Icon>
      <span>粉丝</span>
    </div>
  </div>
  <div class="select-container">
    <div class="select-item">
      <div class="left">
        <Icon name="mobile-setting" class="icon"></Icon>
        <span class="tip">设置</span>
      </div>
      <Icon name="mobile-arrowrightBold" class="icon"  @click="handleToSetting"></Icon>
    </div>
  </div>
</div>
</template>

<style scoped lang="scss">
.me-container{
  padding:10px;
  .tips{
    width: calc(100%);
    height: 30px;
    background:#ffffff;
    border-radius: 10px;
  }
  .me-detail{
    padding:10px 0;
    margin-bottom: 10px;
    width: calc(100% - 0px);
    height: 80px;
    background: #ffffff;
    border-radius: 10px;
    display: flex;
    .detail{
      display: flex;
      margin: 10px;
      .avatar{
        border-radius: 50%;
        width: 60px;
        height: 60px;
        overflow: hidden;
        .img{
          width: 60px;
          height: 60px;
        }
      }
      .info{
        margin-left: 10px;
        .nickname{
          font-size: 16px;
        }
        .id{
          font-size: 12px;
        }
      }
    }
  }
  .grid-container{
    margin-top:20px;
    display: flex;
    border-radius: 10px;
    background: #fff;
    .grid-item{
      padding: 5px;
      flex: 1;
      height: 60px;
      display: flex;
      justify-content: center;
      align-items: center;
      flex-direction: column;
      .icon{
        padding: 5px;
      }
    }
  }
  .select-container{
    margin-top:20px;
    .select-item{
      height: 30px;
      padding: 5px;
      width: calc(100% - 10px);
      border-radius: 10px;
      background: #ffffff;
      display: flex;
      justify-content: space-between;
      .left{
        display: flex;
        align-items: center;
        .tip{
          margin-left: 5px;
        }
      }
      .icon{
        margin:0 5px;
      }
    }
  }
}
</style>