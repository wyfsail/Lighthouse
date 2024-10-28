<template>
  <RouterView></RouterView>
</template>
<script setup>
import {isLoginApi, menuApi, roleApi, userInfoApi} from "@/api/auth.js";
import {onMounted, useTemplateRef} from "vue";
import {useSysStore} from "@/store/index.js";
import {getCurrentInstance} from "vue";
import {MessagePlugin} from "tdesign-vue-next";

const {proxy} = getCurrentInstance()
const sysStore = useSysStore();

onMounted(() => {
  proxy.$modal.fullTrue()
  userInfoApi().then(res => {
    if(res.code===200){
      sysStore.setUserInfo(res.data)
      menuApi().then(res => {
        sysStore.setMenu(res.data)
      })
      roleApi().then(res => {
        sysStore.setUserRole(res.data)
      })
    }else{
      // MessagePlugin.error(res.msg)
      // window.location="/sso/auth"
    }
  })
  .then(() => {
    proxy.$modal.fullFalse()
  }).catch(() => {
    proxy.$modal.fullFalse()
  })
})
</script>