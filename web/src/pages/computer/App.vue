<script setup>
import {onMounted, ref} from 'vue'
import {isLoginApi} from '@/api/auth'

onMounted(()=>{
  isLoginApi().then((res)=>{
    if(res.data){

    }else{
      handleLogin()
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