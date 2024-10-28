<template>
	<up-toast ref="uToastRef"></up-toast>
	<view class="container">
		<view class="info">
			<view>您的</view>
			<view class="text">设备: {{device}}</view>
			<view class="text">地点: {{region}}</view>
			<view class="text">时间: {{formatDate}}</view>
			<view class="text">请求登录</view>
		</view>
		<view class="btn-container">
			<up-button class="item" type="success" @click="handleConfirm">确认</up-button>
			<up-button class="item" @click="handleCanle">取消</up-button>
		</view>
	</view>
</template>

<script setup>
	import {
		onLoad
	} from "@dcloudio/uni-app"
	import {
		ref
	} from "vue"
	import {
		sso_url
	} from "@/common/http.js"

	const uToastRef = ref(null)
	const formatDate = ref(null)
	const show = ref("default")
	const uid = ref(null)
	const timeout = ref(null)
	const device = ref(null)
	const region = ref(null)

	const toFormatDate = (timestamp) => {
		console.log(timestamp)
		// 创建一个 Date 对象  
		    const date = new Date(timestamp * 1); // 如果时间戳是秒，需要乘以1000转换为毫秒  
		  
		    // 获取年、月、日、小时、分钟、秒  
		    const year = date.getFullYear();  
		    const month = String(date.getMonth() + 1).padStart(2, '0'); // 月份从0开始，需要加1，并补零  
		    const day = String(date.getDate()).padStart(2, '0'); // 补零  
		    const hours = String(date.getHours()).padStart(2, '0'); // 补零  
		    const minutes = String(date.getMinutes()).padStart(2, '0'); // 补零  
		    const seconds = String(date.getSeconds()).padStart(2, '0'); // 补零  
		  
		    // 格式化日期时间字符串  
		    const formattedDate = `${year}年${month}月${day}日 ${hours}:${minutes}:${seconds}`;  
		  
		    return formattedDate;
	}

	function handleConfirm() {
		let token = uni.getStorageSync("token")
		if (token == null) {
			uToastRef.value.show({
				type: 'error',
				title: 'token失效',
				message: "token失效",
				complete: function() {
					uni.clearStorageSync()
					uni.redirectTo({
						url: "/pages/login/login"
					})
				}
			})
		}
		uni.request({
			url: sso_url + "/qr/sse/confirm?token=" + token + "&timeout=" + timeout.value + "&uid=" + uid
				.value,
			method: "GET",
			success: function(response) {
				let data = response.data
				if (data?.code == 200) {
					uToastRef.value.show({
						type: 'success',
						title: '登录成功',
						message: "登录成功",
						complete: function() {
							uni.redirectTo({
								url: "/pages/index/index"
							})
						}
					})
				} else if (data?.code == 403) {
					uToastRef.value.show({
						type: 'error',
						title: data.msg,
						message: data.msg,
						complete: function() {
							uni.redirectTo({
								url: "/pages/login/login"
							})
						}
					})
				} else {
					uToastRef.value.show({
						type: 'warning',
						title: data.msg,
						message: data.msg,
						complete: function() {
							uni.redirectTo({
								url: "/pages/index/index"
							})
						}
					})
				}
			},
			fail: function(err) {
				uToastRef.value.show({
					type: 'error',
					title: "网络错误:" + err.errMsg,
					message: "网络错误:" + err.errMsg,
					complete: function() {
						uni.redirectTo({
							url: "/pages/index/index"
						})
					}
				})
			}
		})
	}

	function handleCanle() {
		uni.redirectTo({
			url: "/pages/index/index"
		})
	}
	onLoad((event) => {
		console.log(event)
		uid.value = event.uid
		timeout.value = event.timeout
		device.value = event.device
		region.value = event.region
		formatDate.value = toFormatDate(timeout.value)
	})
</script>

<style lang="scss" scoped>
	.container {
		width: 60%;
		margin: 30% 15% 0 15%;
		display: flex;
		flex-direction: column;
		justify-content: center;
	}

	.info {
		margin: 30px 0;
		.text{
			margin: 10px 0;
		}
	}

	.btn-container {
		.item {
			margin: 20px;
		}
	}
</style>