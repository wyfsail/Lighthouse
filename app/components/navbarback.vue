<template>
	<view>
		<up-navbar :title="props.title"  :autoBack="true" :border="true" :safeAreaInsetTop="true">
			<template #right>
					<up-icon name="list" style="margin-right: 10px;"></up-icon>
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
	const uToastRef = ref(null)

	function showToast(params) {
		uToastRef.value.show({
			...params,
			complete() {
				params.url && uni.navigateTo({
					url: params.url
				});
			}
		});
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