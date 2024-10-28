<template>
	<up-toast ref="uToastRef"></up-toast>
	<view class="container">
		<up-loading-page :loading="load" loading-text="登录中"></up-loading-page>
		<div class="logo-container">
			<image style="height: 100px; width: 100px;margin: auto;"></image><br />
			<text class="tip">登录到</text><br />
			<text class="org">TECGUI</text>
		</div>
		<view class="form">
			<view class="form-item input">
				<up-input placeholder="请输入账号" border="surround" v-model="form.name"></up-input>
			</view>
			<view class="form-item input">
				<up-input placeholder="请输入密码" border="surround" v-model="form.pwd" type="password"></up-input>
			</view>
			<view class="form-item"> <up-button type="primary" text="登录" @click="handleLogin"></up-button></view>
		</view>
	</view>
</template>

<script setup>
	import {
		loginApi,isLoginApi,getLoginInfoApi
	} from "@/api/auth.js"
	import {
		reactive,onMounted,
		ref
	} from "vue"
	const form = reactive({
		name: "",
		pwd: ""
	})
	const uToastRef = ref(null)
	const load = ref(false)
	//登录
	const handleLogin = () => {
		if (form.name == "") {
			uToastRef.value.show({
				type: 'default',
				title: '请输入账号',
				message: "请输入账号"
			})
		} else if (form.pwd == "") {
			uToastRef.value.show({
				type: 'default',
				title: '请输入账号',
				message: "请输入密码"
			})
		} else {
			load.value = true
			loginApi(form).then(res => {
				console.log(res)
				if (res.data.code == 200) {
					load.value = false
					uToastRef.value.show({
						type: 'default',
						title: '登录成功',
						message: "登录成功",
						complete:function() {
							uni.setStorageSync("token",res.data.data)
							uni.redirectTo({
								url: "/pages/index/index"
							})
						}
					})
				} else {
					load.value = false
					uToastRef.value.show({
						type: 'default',
						title: res.data.msg,
						message: res.data.msg
					})
				}
			}).catch(err => {
					load.value = false
					console.log(err)
					uToastRef.value.show({
						type: 'default',
						title: '请求失败',
						message: "网络或服务器错误",
					})
				})
			}
		}
		onMounted(()=>{
			isLoginApi().then(res=>{
				console.log(res.data)
				if(res.data.data){
					uni.redirectTo({
						url: "/pages/index/index"
					})
				}
			})
		})
</script>

<style lang="less" scoped>
	.container {
		width: 70%;
		margin: 0 15%;
	}

	.logo-container {
		height: 30%;
		margin-top: 40%;
		margin-bottom: 20px;

		.tip {
			font-size: 18px;
			font-weight: bold;
		}

		.org {
			font-size: 14px;
		}
	}

	.form {

		.form-item {
			margin-bottom: 20px;
		}

	}
</style>