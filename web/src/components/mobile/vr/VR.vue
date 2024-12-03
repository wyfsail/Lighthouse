<!--
 * @Author: lin 3186513948@qq.com
 * @Date: 2024-12-02 20:15:24
 * @LastEditors: lin 3186513948@qq.com
 * @LastEditTime: 2024-12-02 20:51:48
 * @FilePath: \vr\src\views\VR.vue
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
-->
<template>
  <div class="background">
    <div class="wrapper-vr" ref="wrapper"></div>
    <div class="question">
      <div v-for="(item,index) in questionList" :key="index">{{item}}</div>
    </div>
    <div class="option">
      <div class="icon">
        <Icon v-if="audio" name="mobile-audio" @click="stopPlayer"></Icon>
        <Icon v-else name="mobile-audioClose" @click="startPlayer"></Icon>
      </div>
      <div class="icon">
        <Icon @click="stopConnect" name="mobile-stop"></Icon>
      </div>
    </div>
    <div class="chat-content">
      {{chatContent}}
    </div>
    <div class="input-chat">
      <Input ref="commentRef" style="width: 70vw" v-model:value="chatValue" :placeholder="placeholder"/>
      <van-button class="submit-btn" size="small" type="primary" @click="handleSubmit">发送</van-button>
      <Icon v-if="voice" class="icon" style="color:rgba(22, 93, 255)" name="mobile-voice" @click="stopRec"></Icon>
      <Icon v-else class="icon" style="color:rgba(22, 93, 255)" name="mobile-voiceClose" @click="startRec"></Icon>
    </div>
  </div>
</template>

<script setup>
import {onMounted, onUnmounted, ref, useTemplateRef} from 'vue';
import Icon from "@/components/global/Icon/index.vue"
import AvatarPlatform, {
  PlayerEvents,
  SDKEvents,
} from '@/sdk/index'
import {Input} from "@/components/mobile/components";
import {Message} from "@arco-design/web-vue";

const chatValue=ref("")
const placeholder=ref()
const voice=ref(false)
const audio=ref(false)
const chatContent=ref("")
const avatarPlatform = new AvatarPlatform()
const loading = ref(false)
const wrapperRef = useTemplateRef("wrapper")
const questionList=ref([])
//文本模式
const handleSubmit=()=>{
  if(chatValue.value===""){
    Message.warning("请输入文本")
    return
  }
  avatarPlatform.writeText(chatValue.value, {
    nlp: true
  }).then(()=>{
    chatContent.value=chatValue.value
    chatValue.value=""
  }).catch(e=> {
    // Error
  })
}
//开始录音
const startRec=()=>{
  voice.value=true
  // 2. 启动长语音 （全双工， 一直处于聆听模式）
  avatarPlatform.recorder || avatarPlatform.createRecorder().startRecord(0, ()=>{
    // 停止的回调事件， recorder 主动stop / 被动停止时触发
  }).then(()=> {
    console.log('录音起启动成功')
  })
}
//停止录音
const stopRec=()=>{
  voice.value=false
  // 手动停止上面的录音
  avatarPlatform.recorder || avatarPlatform.createRecorder().stopRecord()
}
//开始播放
const startPlayer=()=>{
  audio.value=true
  avatarPlatform.player.resize() || avatarPlatform.createPlayer().resize()
  avatarPlatform.player.resume()
  avatarPlatform.player.muted=false
}
//停止播放
const stopPlayer=()=>{
  audio.value=false
  avatarPlatform.player.muted=true
}
//启动链接
const startConnect = () => {
  // 获取token, 也可以提前获取，在上一步设置
  avatarPlatform
      .start({
        wrapper: wrapperRef.value
      })
      .then(() => {
        console.log('connected &&  stream play successfully')
        // 注意这里仅是流可以播放， 如果是进页面在用户未交互网页时，代码自动连，
        // 第三步骤 player实例 可能收到PlayerEvents.playNotAllowed事件。
        // 您需要交互层面再次用户点击网页 并主动调用 player.resume() 恢复播放！！
        // 原因：受限于浏览器的自动播放策略
      })
      .catch((e) => {
        // 连接或者流失败，会话停止。
        console.error(e.code, e.message, e.name, e.stack)
      })
}
const stopConnect = () => {
  avatarPlatform.stop()
}
onMounted(() => {
  avatarPlatform
      .setApiInfo({
        appId: '5f07961e',
        apiKey: 'bbd03c95d6591a8fc2c53da933a69793',
        apiSecret: 'NjA1ODUyMGYyNmE4MTZkZmZiNTY3MzAx',
        sceneId: '121944615375998976' // 如果是交互平台创建的项目时 使用
      })
      // 设置全局/连接 参数
      .setGlobalParams({
        avatar_dispatch: {interactive_mode: 0, content_analysis: 0},
        stream: {
          protocol: 'xrtc',
          alpha: 0,
          bitrate: 1000000,
          fps: 25,
        },
        avatar: {
          avatar_id: '110029003', //授权的形象资源id
          width: 720,
          height: 1280,
          scale: 1,
          move_h: 0,
          move_v: 0,
          audio_format: 1,
        },
        tts: {
          vcn: 'x4_yezi', //授权的声音资源id
          speed: 50,
          pitch: 50,
          volume: 100,
        },
        subtitle: {
          subtitle: 1,
          font_color: '#000000',
        },
        background: {
          enabled: false,
          type: 'url',
          data: 'http://cdn.tecgui.cn/images/background.jpg',
        }
      })
  // 可以选择性 按需 进行相关事件监听
  avatarPlatform
      .on(SDKEvents.connected, (initResp) => {
        // 获取到拉流地址
        console.log('sdk event: connected', initResp)
      })
      .on(SDKEvents.stream_start, () => {
        // 引擎侧 首帧 推流开始 （注意：不代表端侧已经开始有画面！）
        console.log('sdk event: stream_start')
      })
      .on(SDKEvents.disconnected, (err) => {
        loading.value = true
        console.log('sdk event: disconnected')
        if (err) {
          // 因为异常 而导致的断开！ 此处可以进行 提示通知等
          console.error('ws link disconnected because of Error')
          console.error(e.code, e.message, e.name, e.stack)
        }
      })
      .on(SDKEvents.asr, (asrData) => {
        // 语音的识别结果
        console.log('sdk event: asr', asrData)
        chatContent.value=asrData.text
      })
      .on(SDKEvents.nlp, (nlpData) => {
        // 理解结果
        console.log('sdk event: nlp', nlpData)
        questionList.value.push(nlpData.answer.text)
      })
      .on(SDKEvents.frame_start, (frameData) => {
        console.log('sdk event: frameBegin', frameData)
      })
      .on(SDKEvents.tts_duration, (sessionData) => {
        console.log('sdk event: duration', sessionData)
      })
      .on(SDKEvents.frame_stop, (frameData) => {
        console.log('sdk event: frameEnd', frameData)
      })
      .on(SDKEvents.error, (error) => {
        console.log('sdk event: error', error)
      })
  // 可以选择性 按需 进行相关事件监听
  const player = avatarPlatform.player || avatarPlatform.createPlayer()
  player
      ?.on(PlayerEvents.play, () => {
        console.log('sdk event: player play')
      })
      .on(PlayerEvents.waiting, () => {
        console.log('sdk event: player waiting')
      })
      .on(PlayerEvents.playing, () => {
        console.log('sdk event: player playing')
      })
      .on(PlayerEvents.playNotAllowed, () => {
        // TODO 由于浏览器限制，如果用户从未对页面进行过交互点击等操作，则无法正常自动播放音视频等
        // 这里需要交互层面引导用户点击屏幕，然后逻辑调用resume 恢复方法
        console.log('sdk event: play not allowed, muted play')
      })
  startConnect()
})
onUnmounted(() => {
  stopConnect()
})
</script>

<style scoped lang="scss">
  .wrapper-vr {
    width: 100vw;
    margin-top: -10vh;
    height: 100vh;
    overflow: hidden;
    border:none;
  }
  .question{
    position: fixed;
    bottom:130px;
    max-width: 50vw;
    max-height:40vh;
    overflow-y: scroll;
    left: 2%;
    line-height: 30px;
    div{
      width: calc(100% - 20px);
      text-align: left;
      background-color: rgba(0, 0, 0, 0.4);
      color:#fff;
      padding:5px;
      border-radius: 10px;
      margin-bottom: 10px;
    }
  }
  .input-chat{
    position: fixed;
    background:#fff;
    padding-top:5px;
    right:1%;
    bottom:1%;
    width: 100vw;
    display: flex;
    justify-content: center;
    align-items: center;
    .icon{
      margin-left: 20px;
    }
  }
  .option{
    position: fixed;
    top:10%;
    right:2%;
    z-index: 100;
    display: flex;
    flex-direction: column;
    .icon {
      padding:5px;
      background-color: rgba(0, 0, 0, 0.4);
      border-radius: 10px;
      color:#fff;
      margin-bottom: 10px;
    }
  }
  .chat-content{
    position: fixed;
    bottom:50px;
    left:0;
    width: 100%;
    display: flex;
    height: 80px;
    justify-content: center;
    align-content: center;
    text-align: center;
    font-size:14px;
    align-items: center;
    line-height:20px;
  }
</style>