<script setup>
import {Input, InputPassword} from "@/components/mobile/components"
import {Button,Link} from "@arco-design/web-vue";
import {reactive} from "vue";
import Footer from "../components/Footer.vue"
import {router} from "@/router/index.js";

/**
 * @description 表单数据
 * @type {Reactive<{password: string, username: string}>}
 */
const fromValue = reactive({
  username: "",
  password: "",
  captcha: ""
})
</script>

<template>
  <div class="login">
    <div class="login-from">
      <Input class="from-item" v-model:value="fromValue.username" shape="round" placeholder="请输入账号"></Input>
      <InputPassword class="from-item" v-model:value="fromValue.password" shape="round"
                     placeholder="请输入密码"></InputPassword>
      <Input class="from-item" v-model:value="fromValue.captcha" shape="round" placeholder="请输入验证码">
        <template #endfix>
          <img class="captcha" alt="" src=""/>
        </template>
      </Input>
      <van-button round size="small" class="submit-btn" type="primary" @click="router.push('/m/page')">登录</van-button>
    </div>
    <div class="links">
      <Link href="/m/reset">忘记密码</Link>
      <span class="space">|</span>
      <Link href="/m/sign">注册账号</Link>
    </div>
    <div class="footer">
      <Footer></Footer>
    </div>
  </div>
</template>

<style scoped lang="scss">
.login {
  .login-from {
    position: absolute;
    top: 30vh;
    left: 15vw;
    width: 70vw;

    .from-item {
      margin-bottom: 10px;

      .captcha {
        width: 60px;
        height: 100%;
      }
    }

    .submit-btn {
      width: 90%;
      margin: 5% 5%;
    }
  }

  .links {
    position: absolute;
    bottom: 30px;
    left: 25vw;
    width: 50vw;
    display: flex;
    padding: 5px 10px;
    justify-content: space-between;

    .space {
      padding: 0 1px;
      line-height: 14px;
    }
  }

  .footer {
    width: 100vw;
    position: absolute;
    bottom: 5px;
  }
}
</style>