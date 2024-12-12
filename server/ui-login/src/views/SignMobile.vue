<script setup>
import {reactive, ref} from "vue";
import {http, params} from "@/utils/http.js";
import {MessagePlugin} from "tdesign-vue-next";

const redirect=params.get("redirect")
const user=ref({
  name:"",
  pwd:"",
  checked:false,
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
const showPsw=ref(false)

const onSubmit = ({validateResult, firstError}) => {
  if (validateResult === true) {
    if (!user.value.checked) {
      MessagePlugin.error('请同意Tecgui服务协议和Tecgui 隐私声明');
      return null;
    }else{
      http.post("/auth/sign", user.value).then(res => {
        if (res.code === 200) {
          MessagePlugin.success(res.msg)
          setTimeout(()=>{
            location.reload();
          },3000)
        } else {
          MessagePlugin.error(res.msg)
        }
      }).catch((e) => {

      })
    }
  }else{
    console.log('Validate Errors: ', firstError, validateResult);
    MessagePlugin.warning(firstError);
  }
};
</script>

<template>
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

    <t-form-item class="check-container" name="checked">
      <t-checkbox v-model="user.checked" class="agree-label">我已阅读并同意 </t-checkbox> <span>Tecgui服务协议</span>
    </t-form-item>

    <t-form-item class="btn-container">
      <t-button block size="large" type="submit"> 注册 </t-button>
    </t-form-item>
  </t-form>
</template>

<style scoped lang="less">
.agree-label{
  display: flex;
}
</style>