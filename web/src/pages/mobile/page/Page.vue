<script setup>
import Navbar from "@/pages/mobile/page/components/Navbar.vue";
import StatusBar from "@/pages/mobile/page/components/StatusBar.vue"
import {onMounted} from "vue";
import {getUserInfo, isLoginApi} from "@/api/auth.js";
import {getExtPath, handleLogin} from "@/utils/auth.js";

import {useDataStore} from "@/stores/index.js";

const store=useDataStore()

onMounted(()=>{
  isLoginApi().then((res)=>{
    if(!res.data&&getExtPath()){
      handleLogin()
    }else if(res.data){
      getUserInfo().then(res=>{
        console.log(res.data)
        store.setUser(res.data)
      })
    }
  })
})
</script>

<template>
  <StatusBar class="status-bar-wrapper">
  </StatusBar>
  <div class="content">
    <RouterView></RouterView>
  </div>
  <Navbar class="navbar-wrapper">
  </Navbar>
</template>

<style scoped>
.status-bar-wrapper{
  height: 50px;
  position: fixed;
  z-index: 401;
  background: var(--color-bg-1);
}
.content{
  position: absolute;
  top: 50px;
  bottom: 60px;
  width: 100%;
  height: calc(100vh - 100px);
  background: var(--color-fill-1);
  overflow-y: scroll;
  z-index: 100;
}
.navbar-wrapper{
  width: 100%;
  height: 30px;
  position: fixed;
  bottom: 0;
  z-index:400;
  background: var(--color-bg-1);
}
</style>