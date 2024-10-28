<template>
	<view>
		<up-navbar :title="props.title" :fixed="false" :autoBack="false" :border="true" :safeAreaInsetTop="true">
			<template #left>
				<text></text>
			</template>
			<template #right>
				<zb-popover placement="bottom-end" class="item-popover">
					<up-icon name="plus" style="margin-right: 10px;"></up-icon>
					<template #content>
						<view class="item" @click="scan">
							<up-icon name="scan" class="icon"></up-icon>
							<text class="text">扫码登录</text>
						</view>
					</template>
				</zb-popover>
			</template>
		</up-navbar>
		<up-toast ref="uToastRef"></up-toast>
	</view>
</template>

<script setup>
	import {
		defineProps
	} from "vue"
	import permision from "@/common/permission.js"
	import {
		onMounted,
		ref
	} from "vue"
	import {
		sso_url
	} from "@/common/http.js"
	import {getURLParams} from "@/common/url.js"

	const uToastRef = ref(null)
	const props = defineProps({
		title: {
			type: String,
			required: true
		}
	})
	const scan = async () => {
		let status = await checkPermission();
		if (status !== 1) {
			return;
		}
		uni.scanCode({
			success: (res) => {
				console.log(res.result)
				scanSuccess(res.result)
			},
			fail: (err) => {
				uToastRef.value.show({
					type: 'warning',
					title: '默认主题',
					message: "当前参数不支持"
				})
			}
		});
	}
	const checkPermission = async (code) => {
		let status = permision.isIOS ? await permision.requestIOS('camera') :
			await permision.requestAndroid('android.permission.CAMERA');
		if (status === null || status === 1) {
			status = 1;
		} else {
			uni.showModal({
				content: "需要相机权限",
				confirmText: "设置",
				success: function(res) {
					if (res.confirm) {
						permision.gotoAppSetting();
					}
				}
			})
		}
		return status;
	}

	function scanSuccess(result) {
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
		if (result.indexOf("tecgui.cn") != -1) {
			//提取参数
			const uid = getURLParams(result, "uid")
			const timeout = getURLParams(result, "t")
			//发送扫描请求
			console.log(sso_url + "/qr/sse/scan?uid=" + uid + "&timeout=" + timeout)
			uni.request({
				method: "GET",
				header: {
					'cn-tecgui': token,
					'Content-Type': 'application/x-www-form-urlencoded;chaset=utf-8',
					'Accept': "*",
				},
				url: sso_url + "/qr/sse/scan?uid=" + uid + "&timeout=" + timeout,
				success: function(response) {
					let data = response.data
					console.log(data)
					if (data?.code == 200) {
						console.log("/pages/login/confirm?uid=" + uid + "&timeout=" + timeout +
							"&device=" + data.data.device + "&region=" + data.data.region)
						uni.navigateTo({
							url: "/pages/login/confirm?uid=" + uid + "&timeout=" + timeout +
								"&device=" + data.data.device + "&region=" + data.data.region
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
						type: 'warning',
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
		} else {
			uToastRef.value.show({
				type: 'warning',
				title: "当前二维码参数尚未支持",
				message: "当前二维码参数尚未支持",
				complete: function() {
					uni.redirectTo({
						url: "/pages/index/index"
					})
				}
			})
		}
	}
	onMounted(() => {

	})
</script>

<style lang="less">
	.item {
		width: 100px;
		display: flex;
		padding: 10px;

		.icon {
			margin: 0 10px;
		}

		.text {
			font-size: 14px;
		}
	}
</style>