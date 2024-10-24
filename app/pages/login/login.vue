<template>
	<view class="container">
		<form @submit="formSubmit" @reset="formReset">
			<tui-list-cell :hover="false">
				<view class="tui-line-cell">
					<view class="tui-title">手机号</view>
					<input placeholder-class="tui-phcolor" class="tui-input" name="username" placeholder="请输入手机号"
						maxlength="50" type="text" />
				</view>
			</tui-list-cell>
			<tui-list-cell :hover="false">
				<view class="tui-line-cell">
					<view class="tui-title">密码</view>
					<input password placeholder-class="tui-phcolor" class="tui-input" name="pwd" placeholder="请输入密码"
						maxlength="50" type="text" />
				</view>
			</tui-list-cell>
			<tui-list-cell :hover="false" unlined>
				<view class="tui-line-cell">
					<view class="tui-title">金额</view>
					<input placeholder-class="tui-phcolor" class="tui-input" name="amount" placeholder="请输入金额,允许保留两位小数"
						maxlength="50" type="digit" />
				</view>
			</tui-list-cell>
			<tui-list-cell :hover="false" unlined>
				<view class="tui-line-cell">
					<view class="tui-title">自定义</view>
					<input placeholder-class="tui-phcolor" class="tui-input" name="custom" placeholder="自定义验证,屏蔽***"
						maxlength="50" />
				</view>
			</tui-list-cell>

			<view class="tui-btn-box">
				<button class="tui-button-primary" hover-class="tui-button-hover" formType="submit"
					type="primary">Submit</button>
				<button class="tui-button-primary tui-button-gray" hover-class="tui-button-gray_hover"
					formType="reset">Reset</button>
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
		name: "username",
		rule: ["required", "isMobile"],
		msg: ["请输入手机号", "请输入正确的手机号"]
	}, {
		name: "password",
		rule: ["required", "isEnAndNo"],
		msg: ["请输入密码", "密码为8~20位数字和字母组合"]
	}, {
		name: "amount",
		rule: ["required", "isAmount"],
		msg: ["请输入金额", "请输入正确的金额，允许保留两位小数"]
	}, {
		name: "custom",
		rule: ["required"],
		msg: ["请输入自定义内容"],
		validator: [{
			msg: "内容不可包含非法字符***",
			method: checkKeyword
		}]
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
<style scoped>
	.container{
		width: 70%;
		margin: auto;
	}
</style>