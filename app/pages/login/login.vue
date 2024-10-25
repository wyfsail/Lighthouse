<template>
	<view class="container">
		<form @submit="formSubmit" @reset="formReset">
			<tui-list-cell :hover="false">
				<view class="tui-line-cell">
					<input placeholder-class="tui-phcolor" class="tui-input" name="name" placeholder="请输入用户名"
						maxlength="50" type="text" />
				</view>
			</tui-list-cell>
			<tui-list-cell :hover="false">
				<view class="tui-line-cell">
					<input password placeholder-class="tui-phcolor" class="tui-input" name="pwd" placeholder="请输入密码"
						maxlength="50" type="text" />
				</view>
			</tui-list-cell>

			<view class="tui-btn-box">
				<button class="tui-button-primary button" hover-class="tui-button-hover" formType="submit"
					type="primary">Submit</button>
			</view>
		</form>
	</view>
</template>

<script setup>
	import form from "@/utils/validation/validation.js"

	function checkKeyword(value) {
		if (~value.indexOf("***")) {
			return false;
		}
		return true;
	}
	//定义表单校验规则
	let rules = [{
		name: "name",
		rule: ["required",],
		msg: ["请输入用户名", "请输入正确的手机号"]
	}, {
		name: "pwd",
		rule: ["required", "isEnAndNo"],
		msg: ["请输入密码", "密码为8~20位数字和字母组合"]
	}];
	const formSubmit = (e) => {
		//进行表单数据
		let formData = e.detail.value;
		//校验
		let checkRes = form.validation(formData, rules);
		if (!checkRes) {
			uni.showToast({
				title: "验证通过!",
				icon: "none"
			});
		} else {
			//校验失败 checkRes 为错误信息
			uni.showToast({
				title: checkRes,
				icon: "none"
			});
		}
	}
	const formReset = (e) => {
		console.log("清空数据")
	}
</script>
<style lang="less" scoped>
	.container{
		width: 70%;
		margin: auto;
	}
	.button{
		border-radius: 25rpx;
	}
</style>