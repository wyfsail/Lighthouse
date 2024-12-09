<template>
  <RouterView></RouterView>
</template>
<script setup>
import {menuApi, roleApi, userInfoApi} from "@/api/auth.js";
import {getCurrentInstance, onMounted} from "vue";
import {useSysStore} from "@/store/index.js";

const {proxy} = getCurrentInstance()
const sysStore = useSysStore();

onMounted(() => {
  proxy.$modal.fullTrue()
  userInfoApi().then(res => {
    if (res.code === 200) {
      sysStore.setUserInfo(res.data)
      menuApi().then(res => {
        sysStore.setMenu(res.data)
      })
      roleApi().then(res => {
        sysStore.setUserRole(res.data)
      })
    } else {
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