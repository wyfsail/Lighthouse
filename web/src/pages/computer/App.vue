<script setup>
import {onMounted, ref} from 'vue'
import {getUserInfo, isLoginApi} from '@/api/auth'
import {getExtPath, handleLogin} from "@/utils/auth.js"
import {useDataStore} from "@/stores/index.js"
const store = useDataStore()

onMounted(()=>{
  isLoginApi().then((res)=>{
    if(!res.data&&getExtPath()){
      handleLogin()
    }else if(res.data){
      getUserInfo().then(res=>{
        store.setUser(res.data)
      })
    }
  })
})

</script>

<template>
  <div class="container">
    <RouterView></RouterView>
  </div>
</template>

<style>
</style>