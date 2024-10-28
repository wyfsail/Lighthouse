<template>
	<NavbarView title="tecgui"></NavbarView>
	<TabbarView active="home"></TabbarView>
</template>

<script setup>
	import {onMounted} from "vue"
	import { TUILogin } from '@tencentcloud/tui-core';
	import {getLoginInfoApi} from "@/api/auth.js"
	import TabbarView from '@/components/tabbar.vue';
	import NavbarView from '@/components/navbar.vue';
	onMounted(()=>{
		getLoginInfoApi().then(res=>{
			console.log(res.data.data)
			 TUILogin.login({
				   SDKAppID: uni.$SDKAppID,
				   userID: res.data.data.username, 
				   userSig: res.data.data.usersign, 
				   useUploadPlugin: true, // If you need to send rich media messages, please set to true.
				   framework: `vue3` // framework used vue2 / vue3
				 }).catch(() => {
					 console.log("err")
				 });
		})
	})
</script>