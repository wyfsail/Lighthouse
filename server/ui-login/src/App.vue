<template>
  <Mobile v-if="mobile"></Mobile>
  <PC v-else></PC>
</template>

<script setup>
import PC from "./views/PC.vue"
import Mobile from "./views/Mobile.vue"
import {onMounted, ref} from "vue";

const mobile=ref(false)
const isMobile=()=>{
  return navigator.userAgent.match(
      /(phone|pad|pod|iPhone|iPod|ios|iPad|Android|Mobile|BlackBerry|IEMobile|MQQBrowser|JUC|Fennec|wOSBrowser|BrowserNG|WebOS|Symbian|Windows Phone)/i
  )
}

onMounted(()=>{
  console.log(isMobile())
  if (isMobile()){
    mobile.value=true
  }

})
</script>