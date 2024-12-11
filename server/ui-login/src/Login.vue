<template>
  <t-form
      ref="form"
      :class="['item-container', `login-${type}`]"
      :data="user"
      :rules="rules"
      label-width="0"
      @submit="onSubmit"
  >
    <template v-if="type === 'password'">
      <t-form-item name="name">
        <t-input v-model="user.name" size="large" placeholder="请输入用户名">
          <template #prefix-icon>
            <t-icon name="user"/>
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
            <t-icon name="lock-on"/>
          </template>
          <template #suffix-icon>
            <t-icon :name="showPsw ? 'browse' : 'browse-off'" @click="showPsw = !showPsw"/>
          </template>
        </t-input>
      </t-form-item>

      <t-form-item name="captcha">
        <t-button :theme="captchaStatus.type" variant="outline" @click="onShow('blockPuzzle')"
                  :disabled="captchaStatus.type==='success'">{{ captchaStatus.text }}
          <template #icon>
            <icon :name="captchaStatus.type==='primary'?'':'check'"/>
          </template>
        </t-button>
      </t-form-item>

      <div class="check-container remember-pwd">
        <t-checkbox>记住账号</t-checkbox>
        <span class="tip" @click="send">忘记密码</span>
      </div>
    </template>

    <!-- 扫码登录 -->
    <template v-else-if="type === 'qrcode'">
      <div class="tip-container">
        <span class="tip">请使用APP扫码登录 </span>
        <span class="refresh" @click="handleRefresh">刷新 <t-icon name="refresh"/> </span>
      </div>
      <img :src="url" width="160" height="160" alt=""/>
    </template>

    <!-- 手机号登录 -->
    <template v-else>
      <t-form-item name="phone">
        <t-input v-model="formData.phone" size="large" placeholder="请输入手机号码">
          <template #prefix-icon>
            <t-icon name="mobile"/>
          </template>
        </t-input>
      </t-form-item>

      <t-form-item class="verification-code" name="verifyCode">
        <t-input v-model="formData.verifyCode" size="large" placeholder="请输入验证码"/>
        <t-button size="large" theme="primary" @click="send">
          发送验证码
        </t-button>
      </t-form-item>
    </template>

    <t-form-item v-if="type !== 'qrcode'" class="btn-container">
      <t-button block size="large" type="submit"> 登录</t-button>
    </t-form-item>

    <div class="switch-container">
      <span v-if="type !== 'password'" class="tip" @click="switchType('password')">账号登录</span>
      <span v-if="type !== 'qrcode'" class="tip" @click="switchType('qrcode')">
          扫码登录
        </span>
      <span v-if="type !== 'phone'" class="tip" @click="switchType('phone')">手机号登录</span>
      <div class="qq-login"  @click="handelQQLogin">
        <img class="img" src="@/static/qq.png" alt="qq登录"/>
        <span class="tip-text">QQ登录</span>
      </div>
    </div>
  </t-form>
  <Verify
      mode="pop"
      @success="handleSuccess"
      :captchaType="captchaType"
      :imgSize="{width:'400px',height:'200px'}"
      ref="captcha"
  ></Verify>
</template>

<script setup type="text/babel">
import Verify from './verifition/Verify.vue'
import {MessagePlugin} from 'tdesign-vue-next';
import {onMounted, onUnmounted, reactive, ref, useTemplateRef} from 'vue';
import {uuid} from "./utils/uuid.js"
import {http, params} from "./utils/http"
import {Icon} from "tdesign-icons-vue-next";

const verify = useTemplateRef("captcha")
const captchaType = ref('')
const onShow = (type) => {
  if (captchaStatus.type === "primary") {
    captchaType.value = type
    verify.value.show()
  } else {
    MessagePlugin.success("已验证")
  }
}
const handleSuccess = (res) => {
  user.verification = res
  captchaStatus.type = "success"
  captchaStatus.text = "验证成功"
}
const handelQQLogin=()=>{
  window.location.href='/oauth/qq/render'
}
const redirect = params.get("redirect")

const INITIAL_DATA = {
  phone: '',
  account: 'admin',
  password: 'admin',
  verifyCode: '',
  checked: false,
};

const type = ref('password');
const captchaStatus = reactive({
  type: "primary",
  text: "点击验证"
})
const form = ref();
const formData = ref({...INITIAL_DATA});
const showPsw = ref(false);

const switchType = (val) => {
  type.value = val;
};

const user = reactive({
  pwd: "",
  name: "",
  verification: null,
  captcha: {},
  redirect: redirect,
})
const onSubmit = ({validateResult, firstError}) => {
  if (validateResult === true) {
    console.log(user.verification)
    if (user.verification !== null) {
      http.post("/sso/doLogin", user).then(res => {
        if (res.code === 200) {
          MessagePlugin.success(res.msg)
          location.reload();
        } else {
          MessagePlugin.error(res.msg)
        }
      }).catch((e) => {

      })
    } else {
      MessagePlugin.error("请进行人机验证");
    }
  } else {
    console.log('Validate Errors: ', firstError, validateResult);
    MessagePlugin.warning(firstError);
  }
};
// function isChinaMobilePhone(phone) {
//   const reg = new RegExp(/^(13[456789]|147|15[012789]|178|18[23478]|198)[0-9]{8}$/);
//   return reg.test(phone)
// }
const send = () => {
  // if (isChinaMobilePhone(user.phone)) {
  //   http.post("/v2/captcha/sms", {phone: user.phone}).then(res => {
  //     if (res.code === 200) {
  //       MessagePlugin.success(res.msg)
  //       let index=60;
  //       submitButtonStatus.disabled=true
  //       setInterval(()=>{
  //         index--;
  //         if(index===0){
  //           submitButtonStatus.disabled=false
  //           clearInterval(this)
  //         }else{
  //           submitButtonStatus.time=index
  //         }
  //       },1000)
  //     } else {
  //       MessagePlugin.error(res.msg)
  //     }
  //   })
  // } else {
  //   MessagePlugin.warning("请正确填写手机号码")
  // }
  MessagePlugin.error("尚未开通该功能")
}
// const rePassword = (val) =>
//     new Promise((resolve) => {
//       const timer = setTimeout(() => {
//         resolve(user.password === val);
//         clearTimeout(timer);
//       });
//     });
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
// const sendBtn = computed(() => {
//   if (submitButtonStatus.disabled) {
//     return submitButtonStatus.text = `${submitButtonStatus.time}s后重试`
//   } else {
//     return submitButtonStatus.text = "发送验证码"
//   }
// })
const handleQrLogin = () => {
  if (redirect !== null) {
    window.location.href = "/qr?redirect=" + redirect
  } else {
    window.location.href = "/qr"
  }
}

//扫码部分
const timeOutSet = new Set()
const uid = ref("")
const url = ref("")
const evtSource = ref(null)
const state = reactive({
  scan: false,
  timeout: false,
  load: false
})

const handleRefresh = () => {
  if (evtSource.value.readyState === evtSource.value.CLOSED) {
    uid.value = uuid(20, 6)
    evtSource.value = new EventSource("/qr/sse/create?uid=" + uid.value);
    evtSource.value.onmessage = function (event) {
      const data = JSON.parse(event.data);
      switch (data.code) {
        case 200:
          url.value = data.qr;
          timeOutComputed(evtSource.value)
          break;
        case 201:
          state.scan = true
          break;
        case 203:
          state.timeout = true
          evtSource.value.close()
          break;
        case 202:
          state.scan = false
          state.load = true
          Cookies.set('cn-tecgui', data.token, {expires: cookieDay(data.timeout), path: '/'})
          setTimeout(() => {
            if (redirect != null) {
              window.location.href = "/?redirect=" + redirect
            } else {
              window.location.href = "/"
            }
          }, 2000)
          break;
        default:
          break;
      }
    };
  } else {
    http.get("/qr/sse/refresh?uid=" + uid.value)
  }
}
const timeOutComputed = (event) => {
  for (const timer of timeOutSet) {
    clearTimeout(timer);
  }
  state.timeout = false
  state.scan = false
  const timer = setTimeout(() => {
    state.timeout = true
    state.scan = false
    clearTimeout(this)
    http.get("qr/sse/close?uid=" + uid.value)
    event.close()
  }, 60000)
  timeOutSet.add(timer)
}
const cookieDay = (m) => {
  let n = m / 60 / 60 / 24
  console.log(n)
  return n < -1 ? -1 : n
}
onMounted(() => {
  uid.value = uuid(20, 6)
  evtSource.value = new EventSource("/qr/sse/create?uid=" + uid.value);
  evtSource.value.onmessage = function (event) {
    const data = JSON.parse(event.data);
    switch (data.code) {
      case 200:
        url.value = data.qr;
        timeOutComputed(evtSource.value)
        break;
      case 201:
        state.scan = true
        break;
      case 203:
        state.timeout = true
        evtSource.value.close()
        break;
      case 202:
        state.scan = false
        state.load = true
        Cookies.set('cn-tecgui', data.token, {expires: cookieDay(data.timeout), path: '/'})
        setTimeout(() => {
          if (redirect != null) {
            window.location.href = "/?redirect=" + redirect
          } else {
            window.location.href = "/"
          }
        }, 2000)
        break;
      default:
        break;
    }
  };
})
onUnmounted(() => {
  http.get("/qr/sse/close?uid=" + uid.value)
})
</script>

<style lang="less" scoped>
.qq-login{
  margin: 10px 0;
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
@import './static/index.less';
</style>