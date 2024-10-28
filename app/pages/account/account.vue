<template>
	<TabbarView active="account"></TabbarView>
	<view>
		<up-navbar :fixed="false" :is-back="false" title="　" :border-bottom="false">
			<template #left>
				<text></text>
			</template>
			<view class="u-flex u-row-right" style="width: 100%;">
				<view class="camera u-flex u-row-center">
					<up-icon name="camera-fill" color="#000000" size="48"></up-icon>
				</view>
			</view>
		</up-navbar>
		<view class="flex">
			<view class="content">
			<view class="avatar item" >
				<up-avatar :src="pic" size="60" shape="square"></up-avatar>
			</view>
			<view class="item detail">
				<view class="nick-name">nickname</view>
				<view class="u-font-14 u-tips-color">tid:<text class="uid">00000000</text></view>
			</view>
			</view>
			<view class="item right">
				<up-icon name="arrow-right" color="#969799" size="20"></up-icon>
			</view>
		</view>
		
		<view class="u-m-t-20">
			<up-cell-group>
				<up-cell icon="setting" title="设置" @click="openSetting"></up-cell>
			</up-cell-group>
		</view>
	</view>
</template>

<script setup>
	import TabbarView from '@/components/tabbar.vue';
	const openSetting=()=>{
		uni.redirectTo({
			url: "/pages/setting/setting"
		})
	}
</script>

<style lang="scss">
page{
	background-color: #ededed;
}

.camera{
	width: 54px;
	height: 44px;
			
	&:active{
		background-color: #ededed;
	}
}
.avatar{
	margin-right:30px;
}
.item{
	margin:0 10px;
}
.detail{
	margin-top:20px;
	.nick-name{
		font-size:16px;
	}
	.uid{
		padding-left:10px;
	}
}
.right{
	margin-top:20px;
}
.user-box{
	background-color: #fff;
}
.u-cell-group {
	background-color: #fff;
}
.flex{
	display:flex;
	align-items: center;
	justify-content: space-between;
	height: 80px;
	background: #ffffff;
	margin-bottom: 5px;
}
.content{
	display:flex;
}
</style>
