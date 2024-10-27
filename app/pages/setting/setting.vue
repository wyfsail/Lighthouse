<template>
	<up-toast ref="uToastRef"></up-toast>
	<view class="container">
		<up-button type="error" @click="handleLogout">退出登录</up-button>
	</view>
</template>

<script setup>
	import {
		reactive,onMounted,
		ref
	} from "vue"
	import {logoutApi} from "@/api/auth.js"
	const uToastRef = ref(null)
	const handleLogout=()=>{
		logoutApi().then(()=>{
			uToastRef.value.show({
				type: 'default',
				title: '退出登录成功',
				message: "退出登录成功",
				complete:function() {
					uni.clearStorageSync()
					uni.redirectTo({
						url: "/pages/login/login"
					})
				}
			})
		})
	}
</script>

<style lang="scss" scoped>
.container{
	width: 80%;
	margin: 20px 10%;
}
</style>
