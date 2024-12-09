<template>
  <t-form
      ref="form"
      :class="['item-container', `register-${type}`]"
      :data="formData"
      :rules="FORM_RULES"
      label-width="0"
      @submit="onSubmit"
  >
    <template v-if="type == 'name'">
      <t-form-item name="name">
        <t-input v-model="formData.name" :maxlength="11" size="large" placeholder="请输入您的用户名">
          <template #prefix-icon>
            <t-icon name="user"/>
          </template>
        </t-input>
      </t-form-item>
    </template>

    <template v-if="type == 'email'">
      <t-form-item name="email">
        <t-input v-model="formData.email" type="text" size="large" placeholder="请输入您的邮箱">
          <template #prefix-icon>
            <t-icon name="mail"/>
          </template>
        </t-input>
      </t-form-item>
    </template>

    <t-form-item name="pwd">
      <t-input
          v-model="formData.pwd"
          size="large"
          :type="showPsw ? 'text' : 'password'"
          clearable
          placeholder="请输入登录密码"
      >
        <template #prefix-icon>
          <t-icon name="lock-on"/>
        </template>
        <template #suffix-icon>
          <t-icon :name="showPsw ? 'browse' : 'browse-off'" @click="showPsw = !showPsw"/>
        </template>
      </t-input>
    </t-form-item>

    <t-form-item class="check-container" name="checked">
      <t-checkbox v-model="formData.checked" class="agree-label">我已阅读并同意</t-checkbox>
      <span>Tecgui服务协议</span> 和
      <span>Tecgui 隐私声明</span>
    </t-form-item>

    <t-form-item>
      <t-button block size="large" type="submit"> 注册</t-button>
    </t-form-item>

    <div class="switch-container">
      <span class="tip" @click="switchType(type === 'name' ? 'email' : 'name')">{{
          type === 'name' ? '邮箱注册' : '用户名注册'
        }}</span>
    </div>
  </t-form>
</template>

<script setup>
import {http} from "./utils/http.js"
import {MessagePlugin} from 'tdesign-vue-next';
import {ref} from 'vue';

const INITIAL_DATA = {
  name: '',
  email: '',
  pwd: '',
  verifyCode: '',
  checked: false,
};

const FORM_RULES = {
  name: [
    {required: true, message: '用户名必填', type: 'error'},
    {
      min: 5,
      message: '用户名至少5位',
      type: 'error',
    }],
  email: [
    {required: true, message: '邮箱必填', type: 'error'}, {
      min: 4,
      message: '邮箱至少4位',
      type: 'error',
    },
    {email: true, message: '请输入正确的邮箱', type: 'warning'},
  ],
  pwd: [{required: true, message: '密码必填', type: 'error'},
    {
      min: 6,
      message: '密码至少6位',
      type: 'error',
    }],
};

const type = ref('name');

const form = ref();
const formData = ref({...INITIAL_DATA});

const showPsw = ref(false);

const emit = defineEmits(['registerSuccess']);

const onSubmit = (ctx) => {
  if (ctx.validateResult === true) {
    if (!formData.value.checked) {
      MessagePlugin.error('请同意Tecgui服务协议和Tecgui 隐私声明');
      return;
    } else {
      http.post("/auth/sign", formData.value).then(res => {
        if (res.code === 200) {
          MessagePlugin.success(res.msg)
          emit('registerSuccess');
        } else {
          MessagePlugin.error(res.msg)
        }
      }).catch((e) => {

      })
    }
  }
};

const switchType = (val) => {
  form.value.reset();
  type.value = val;
};
</script>

<style lang="less" scoped>
@import './static/index.less';

.agree-label :deep(.t-checkbox__label) {
  color: var(--td-text-color-primary);
}
</style>