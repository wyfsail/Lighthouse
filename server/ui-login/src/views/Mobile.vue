<script setup>

import {reactive, ref} from "vue";
import {http, params} from "@/utils/http.js";
import {MessagePlugin} from "tdesign-vue-next";

const redirect=params.get("redirect")
const user=reactive({
  name:"",
  pwd:"",
  redirect:redirect
})
const rules = {
  pwd: [{required: true, message: '密码必填', type: 'error', trigger: 'blur'}, {
    min: 6,
    message: '密码至少为6位',
    type: 'error',
  },],
  name: [{required: true, message: "账号不能为空", trigger: "blur"}, {
    min: 5,
    message: "长度至少5位",
    type: "error"
  }],
};

const handelQQLogin=()=>{
  window.location.href='/oauth/qq/render'
}

const showPsw=ref(false)

const onSubmit = ({validateResult, firstError}) => {
  if (validateResult === true) {
      http.post("/sso/doLogin", user).then(res => {
        if (res.code === 200) {
          MessagePlugin.success(res.msg)
          location.reload();
        } else {
          MessagePlugin.error(res.msg)
        }
      }).catch((e) => {

      })
  }else{
    console.log('Validate Errors: ', firstError, validateResult);
    MessagePlugin.warning(firstError);
  }
};
</script>

<template>
  <div class="login-mobile">
    <h4>TECGUI</h4>
    <h5>SSO</h5>
    <div class="login-form">
    <t-form ref="form"
            style="width: 80vw"
            :class="['item-container']"
            :data="user"
            :rules="rules"
            label-width="0"
            @submit="onSubmit">
      <t-form-item name="name">
        <t-input v-model="user.name" size="large" placeholder="请输入用户名">
          <template #prefix-icon>
            <t-icon name="user" />
          </template>
        </t-input>
      </t-form-item>

      <t-form-item name="pwd">
        <t-input
            v-model="user.pwd"
            size="large"
            :type="showPsw ? 'text' : 'password'"
            clearable
            placeholder="请输入密码"
        >
          <template #prefix-icon>
            <t-icon name="lock-on" />
          </template>
          <template #suffix-icon>
            <t-icon :name="showPsw ? 'browse' : 'browse-off'" @click="showPsw = !showPsw" />
          </template>
        </t-input>
      </t-form-item>
      <t-form-item class="btn-container">
        <t-button block size="large" type="submit"> 登录 </t-button>
      </t-form-item>
    </t-form>
  </div>
    <div class="qq-login"  @click="handelQQLogin">
      <img class="img" src="@/static/qq.png" alt="qq登录"/>
      <span class="tip-text">QQ登录</span>
    </div>
  </div>
</template>

<style scoped lang="less">
.login-mobile{
  background: url("@/static/mobile-bg.webp") no-repeat 100% 100%;
  width: 100vw;
  height: 100vh;
  display: flex;
  justify-content: center;
  flex-direction: column;
  overflow: hidden;
  h4,h5{
    margin-block-start: 0;
    margin-block-end: 0;
    text-align: center;
  }
  h4{
    font-size: 18px;
  }
  h5{
    font-size: 16px;
  }
  .login-form{
    display: flex;
    justify-content: center;
  }
}

.qq-login{
  margin: 10px 10vw;
  display: flex;
  align-items: center;
  color: black;
  cursor: pointer;
  .img{
    width: 20px;
    height: 24px;
    margin-right: 10px;
  }
}
</style>