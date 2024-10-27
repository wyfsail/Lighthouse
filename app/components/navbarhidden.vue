<template>
	<view>
		<up-navbar :title="props.title" :fixed="false" :autoBack="false" :border="true" :safeAreaInsetTop="true">
			<template #left>
				<text></text>
			</template>
			<template #right>
				<text></text>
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
		onMounted,ref
	} from "vue"
	const props = defineProps({
		title: {
			type: String,
			required: true
		}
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