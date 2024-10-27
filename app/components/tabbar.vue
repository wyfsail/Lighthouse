<template>
	<view class="navbar">
		<up-tabbar :placeholder="false" :value="props.active" @change="name => menu = name" :fixed="false"
			:safeAreaInsetBottom="true" :border="true">
			<up-tabbar-item text="首页" icon="home" name="home" @click="openHome"></up-tabbar-item>
			<up-tabbar-item text="消息" icon="chat" name="message" @click="openConversationList"></up-tabbar-item>
			<up-tabbar-item text="应用" icon="grid" name="application" @click="openApp"></up-tabbar-item>
			<up-tabbar-item text="联系人" icon="man-add" name="group" @click="openGroup"></up-tabbar-item>
			<up-tabbar-item text="我的" name="account" icon="account" @click="openAccount"></up-tabbar-item>
		</up-tabbar>
	</view>
</template>
<script setup>
	import {
		ref
	} from "vue"
	const props = defineProps({
		active: {
			type: String,
			required: true
		}
	})
	const openHome = () => {
		uni.navigateTo({
			url: '/pages/index/index',
	        animationType: 'none'
		});
	}
	const openConversationList = () => {
		uni.navigateTo({
			url: '/TUIKit/components/TUIConversation/index',
	        animationType: 'none'
		});
	}
	const openApp = () => {
		uni.navigateTo({
			url: '/pages/application/application',
	        animationType: 'none'
		});
	}
	const openAccount = () => {
		uni.navigateTo({
			url: '/pages/account/account',
	        animationType: 'none'
		});
	}
	const openGroup = () => {
		uni.navigateTo({
			url: '/TUIKit/components/TUIContact/index',
	        animationType: 'none'
		});
	}
</script>

<style lang="less" scoped>
	.navbar {
		position: fixed;
		bottom: 0;
		left: 0;
		width: 100%;
		padding-bottom: 2%;
		background: #ffffff;
	}
</style>