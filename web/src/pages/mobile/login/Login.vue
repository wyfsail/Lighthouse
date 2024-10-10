<script setup>
import {Input,InputPassword} from "@/components/mobile/components"
import {reactive} from "vue";
const fromValue=reactive({
  username:"",
  password:""
})
</script>

<template>
  <div class="login">
    <Input v-model:value="fromValue.username" shape="round" placeholder="请输入账号"></Input>
    <InputPassword v-model:value="fromValue.password" shape="round" placeholder="请输入密码"></InputPassword>
  </div>
</template>

<style scoped lang="scss">
.login{
  position: absolute;
  top: 30vh;
  margin: auto;
  width: 70vw;
}
</style>