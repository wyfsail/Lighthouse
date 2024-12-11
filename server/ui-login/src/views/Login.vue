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

      <t-form-item name="captcha">
        <t-button :theme="captchaStatus.type" variant="outline" @click="onShow('blockPuzzle')" :disabled="captchaStatus.type==='success'">{{captchaStatus.text}}
          <template #icon><icon :name="captchaStatus.type==='primary'?'':'check'"/></template></t-button>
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
        <span class="refresh" @click="handleRefresh">刷新 <t-icon name="refresh" /> </span>
      </div>
      <div style="height: 150px;width: 150px"></div>
      <div class="qr-over container" v-if="state.scan">
        <img alt="success" class="icon" src="@/static/svg/success.svg">
        <p class="tag">已扫描</p>
        <p class="tips">请确认登录</p>
      </div>
      <div class="qr-refresh container" v-if="state.timeout">
        <img alt="error" class="icon" src="@/static/svg/error.svg">
        <p class="tag">已过期</p>
      </div>
      <div class="qr-load container" v-if="state.load">
        <div class="loader-ani"></div>
        <p class="tag">登录成功</p>
      </div>
      <div class="qr-img container">
        <img id="qr-img" :src="url" alt="扫码登录">
      </div>
    </template>

    <!-- 手机号登录 -->
    <template v-else>
      <t-form-item name="phone">
        <t-input v-model="formData.phone" size="large" placeholder="请输入手机号码">
          <template #prefix-icon>
            <t-icon name="mobile" />
          </template>
        </t-input>
      </t-form-item>

      <t-form-item class="verification-code" name="verifyCode">
        <t-input v-model="formData.verifyCode" size="large" placeholder="请输入验证码" />
        <t-button size="large" theme="primary" @click="send">
          发送验证码
        </t-button>
      </t-form-item>
    </template>

    <t-form-item v-if="type !== 'qrcode'" class="btn-container">
      <t-button block size="large" type="submit"> 登录 </t-button>
    </t-form-item>

    <div class="switch-container">
      <span v-if="type !== 'password'" class="tip" @click="switchType('password')">账号登录</span>
      <span v-if="type !== 'qrcode'" class="tip" @click="switchType('qrcode')">
          扫码登录
        </span>
      <span v-if="type !== 'phone'" class="tip" @click="switchType('phone')">手机号登录</span>
      <div class="auth">
        <div class="auth-login"  @click="handelQQLogin">
          <img class="img" src="@/static/qq.png" alt="qq登录"/>
          <span class="tip-text">QQ登录</span>
        </div>
        <div class="auth-login"  @click="handelGiteeLogin">
          <img class="img" src="@/static/gitee.jpg" alt="github登录"/>
          <span class="tip-text">Gitee登录</span>
        </div>
        <div class="auth-login"  @click="handelGitHubLogin">
          <img class="img" src="@/static/GitHub.svg" alt="github登录"/>
          <span class="tip-text">GitHub登录</span>
        </div>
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

<script setup  type="text/babel">
import Verify from '@/verifition/Verify.vue'
import { MessagePlugin } from 'tdesign-vue-next';
import {getCurrentInstance, onMounted, onUnmounted, reactive, ref, useTemplateRef} from 'vue';
import {uuid} from "@/utils/uuid.js"
import { useCookies } from "vue3-cookies";

import {http,params} from "@/utils/http"
import {Icon} from "tdesign-icons-vue-next";

const { cookies } = useCookies();
const {proxy}=getCurrentInstance()
const verify = useTemplateRef("captcha")
const captchaType = ref('')
const onShow = (type)=>{
  if(captchaStatus.type==="primary"){
    captchaType.value = type
    verify.value.show()
  }else{
    MessagePlugin.success("已验证")
  }
}
const handelQQLogin=()=>{
  window.location.href='/oauth/qq'+"?uri="+window.location.href
}
const handelGitHubLogin=()=>{
  window.location.href='/oauth/github'+"?uri="+window.location.href
}
const handelGiteeLogin=()=>{
  window.location.href='/oauth/gitee'+"?uri="+window.location.href
}
const handleSuccess = (res)=>{
  user.verification=res
  captchaStatus.type="success"
  captchaStatus.text="验证成功"
}
const redirect=params.get("redirect")

const INITIAL_DATA = {
  phone: '',
  account: 'admin',
  password: 'admin',
  verifyCode: '',
  checked: false,
};

const type = ref('password');
const captchaStatus=reactive({
  type:"primary",
  text:"点击验证"
})
const form = ref();
const formData = ref({ ...INITIAL_DATA });
const showPsw = ref(false);
const times=ref(0)

const switchType = (val) => {
  type.value = val;
};

const user = reactive({
  pwd: "",
  name: "",
  verification:null,
  captcha:{},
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
  }else{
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
const handleQrLogin=()=>{
  if(redirect!==null){
    window.location.href="/qr?redirect="+redirect
  }else{
    window.location.href="/qr"
  }
}

//扫码部分
const timeOutSet=new Set()
const uid=ref("")
const url=ref("data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAEsAQAAAABRBrPYAAACQElEQVR42u2auZGEMBBFW4WBSQiEotAgNEIhBMw1pujtE4lZjPU/GKMa6eF09fkF8X+eg17sxQCwg/QZ9W/hn0mWc5CfjfhjJwUOm2XzM6aNdlqEluOlfOJdOGwj2dHllFN5SRY1n7x7KI2LLWa+Te027XVFx6iuJCG1VzbzbUuBxdJn5I+EVOWg+SkAETDPvUdYql8eUjQAlhV45tVdh8KRHos4AKaRFdVZHWn26mypRs22wGFSj0liSVONuM4kudfdqvUwcJhmFXUdTzVEHO/S3W44mB24pbRPWdVukoKtr20BCIXFcw7S4UsbN7RN8S44zDs2zzGKRdK1VDN3KRoF89Z+1K6FsnGjydsV6+3QMDbXMQ8qYTC1oqTge2TBYNfIo33tVYwkpHQUFPMVNEwjiwarQrrMKZv4Zu0DEAajqzo32UQmQspNNMwsdcROyCZ79RNIzOw2adfiugC1Z+YuslCwXXUBCynt6WXWCenVsRUOU9cpHlnnkLKJD0AuFqBhMQN6jrF/Jr1mdV4ZDUu9RJbUoocs2dwXcShM1Weiu0rAfpkDiNmB9bWecM11Kkf6xcSGFlKhEqhekhMhGmYh5TdYhpUmHfRDMQp2zXmWVVJbjCrUdzUoWLsTz2nYrinkpXsRx8HyPssalKAnjvPaVWcYLFWClVxYi77Wlca/YgIMpstXu3I06RUQ02l4DJVAmpdF6YdvCQAw/65GDjhpv/E0K34FIAIWd+LuM0pTDMXewxQ07P0K8cVe7P/YL63y8NLUQIXYAAAAAElFTkSuQmCC")
const evtSource=ref(null)
const state=reactive({
  scan:false,
  timeout:false,
  load:false
})

const handleRefresh=()=>{
  if(evtSource.value.readyState===evtSource.value.CLOSED) {
    uid.value=uuid(20,6)
    evtSource.value = new EventSource("/qr/sse/create?uid="+uid.value);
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
          cookies.set('cn-tecgui', data.token, cookieDay(data.timeout))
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
  }else{
    http.get("/qr/sse/refresh?uid=" + uid.value)
  }
}
const timeOutComputed=(event)=>{
  for (const timer of timeOutSet) {
    clearTimeout(timer);
  }
  state.timeout=false
  state.scan=false
  const timer=setTimeout(()=>{
    state.timeout=true
    state.scan=false
    clearTimeout(this)
    http.get("qr/sse/close?uid="+uid.value)
    event.close()
  },60000)
  timeOutSet.add(timer)
}
const cookieDay=(m)=>{
  let n=m/60/60/24
  console.log(n)
  return n<-1?-1:n
}
onMounted(()=>{
  uid.value=uuid(20,6)
  evtSource.value = new EventSource("/qr/sse/create?uid="+uid.value);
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
        cookies.set('cn-tecgui', data.token, cookieDay(data.timeout))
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
onUnmounted(()=>{
  http.get("/qr/sse/close?uid="+uid.value)
})
</script>

<style lang="less" scoped>
@import '@/static/index.less';
.title-container{
  margin: 30px 0;
}
.title-container h5{
  margin-block-start: 0;
  margin-block-end: 0;
}

.title{
  text-align: center;
  font-size: 16px;
}
.qr-container{
  position: relative;
  width: 200px;
  height: 200px;
}
.container{
  text-align: center;
  position: absolute;
  top: 220px;
  left: 10px;
  width: 150px;
  height: 150px;
}
.container p{
  margin-block-start: 0;
  margin-block-end: 0;
  padding: 5px 0;
}
.container .icon{
  width: 30px;
  height: 30px;
}
.container .tag{
  font-size: 14px;
}
.container .tips{
  font-size: 12px;
}
.qr-over{
  z-index: 150;
  text-align: center;
  background: rgba(255,255,255,.9);
}
.qr-refresh{
  z-index: 200;
  text-align: center;
  background: rgba(255,255,255,.95);
}
.qr-refresh{
  z-index: 200;
  text-align: center;
  background: rgba(255,255,255,.95);
}
.qr-load{
  z-index: 200;
  text-align: center;
  background: rgba(255,255,255,.95);
}
.qr-over, .qr-refresh, .qr-load{
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-content: center;
  align-items: center;
}
.refresh{
  color: var(--color-primary-primary);
  padding: 0 3px;
  cursor: pointer;
}
.qr-img{
  z-index: 100;
}
.qr-img img{
  position: relative;
  width: 150px;
  height: 150px;
}

@keyframes rotation {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}


.loader-ani {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  border-top: 4px solid #165DFF;
  border-right: 4px solid transparent;
  -webkit-animation: rotation 1s linear infinite;
  animation: rotation 1s linear infinite;
}

.loader-ani::after {
  content: "";
  position: absolute;
  left: 0;
  top: 0;
  width: 48px;
  height: 48px;
  border-radius: 50%;
  border-bottom: 4px solid #00B42A;
  border-left: 4px solid transparent;
}
.auth{
  display: flex;
}
.auth-login{
  width: 120px;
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
</style>