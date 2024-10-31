<script setup>
import {ref} from "vue"
import Icon from "@/components/global/Icon/index.vue"

const pageList=ref([{
  id:"",
  title:"",
  content:""
},{
  id:"",
  title:"",
  content:""
}])
</script>

<template>
<div class="home-container">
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
          <div class="content">xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</div>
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
  .page-list{
    .page-content{
      margin: 10px;
      .page-item{
        width: 100%;
        height: 160px;
        background: var(--color-bg-5);
        border-radius: 10px;
        margin-bottom: 10px;
        .header{
          height: 40px;
          padding: 10px 10px 0 10px;
          display: flex;
          justify-content: space-between;
          .user-detail{
            display: flex;
            align-items: center;
            .avatar{
              width: 40px;
              height: 40px;
              border-radius: 50%;
            }
            .nickname{
              margin-left:10px;
              display: inline-block;
              line-height: 30px;
              vertical-align: middle;
              font-size:14px;
            }
          }
          .tag{
            width:50px;
            margin: 5px 0;
            height: 20px;
            border-radius: 20px;
            background: rgb(var(--arcoblue-6));
            padding:5px 10px;
            color:#fff;
            line-height: 20px;
            text-align: center;
          }
        }
        .body{
          margin: 10px;
          width:calc(100% - 20px);
          .content{
            width:100%;
            height: 50px;
            word-break: break-all;
            overflow: hidden;
            text-overflow: ellipsis;
            text-indent: 2em;
          }
        }
        .footer{
          display: flex;
          justify-content: end;
          margin-top: 10px;
          height:30px;
          .item{
            margin-right: 20px;
          }
        }
      }
    }
  }
}
</style>