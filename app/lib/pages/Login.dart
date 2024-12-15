import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

import '../utils/httpUtil.dart';

class LoginPage extends StatefulWidget {
  const LoginPage({super.key});

  @override
  _LoginPageState createState() => _LoginPageState();
}

class _LoginPageState extends State<LoginPage> {
  final TextEditingController _phoneController = TextEditingController();
  final TextEditingController _passwordController = TextEditingController();
  bool _isPasswordVisible = false;
  bool _isLoading = false;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.white,
      appBar: AppBar(
        backgroundColor: Colors.transparent,
        elevation: 0,
        systemOverlayStyle: SystemUiOverlayStyle.dark,
      ),
      body: SingleChildScrollView(
        child: Padding(
          padding: EdgeInsets.symmetric(horizontal: 30),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              SizedBox(height: 40),
              // Logo
              Center(
                child: Container(
                  width: 80,
                  height: 80,
                  decoration: BoxDecoration(
                    color: Color(0xFF07C160),
                    borderRadius: BorderRadius.circular(16),
                  ),
                  child: const Icon(
                    Icons.person,
                    size: 50,
                    color: Colors.white,
                  ),
                ),
              ),
              const SizedBox(height: 40),
              // 账号输入框
              _buildInputField(
                controller: _phoneController,
                hintText: '账号',
                keyboardType: TextInputType.text,
              ),
              const SizedBox(height: 20),
              // 密码输入框
              _buildInputField(
                controller: _passwordController,
                hintText: '密码',
                isPassword: true,
                isPasswordVisible: _isPasswordVisible,
                onVisibilityChanged: (value) {
                  setState(() {
                    _isPasswordVisible = value;
                  });
                },
              ),
              const SizedBox(height: 30),
              // 登录按钮
              Container(
                width: double.infinity,
                height: 44,
                child: ElevatedButton(
                  onPressed: _isLoading ? null : _handleLogin,
                  style: ElevatedButton.styleFrom(
                    backgroundColor: const Color(0xFF07C160),
                    shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(4),
                    ),
                  ),
                  child: _isLoading
                      ? const SizedBox(
                          width: 24,
                          height: 24,
                          child: CircularProgressIndicator(
                            strokeWidth: 2,
                            valueColor:
                                AlwaysStoppedAnimation<Color>(Colors.white),
                          ),
                        )
                      : const Text(
                          '登录',
                          style: TextStyle(
                            fontSize: 16,
                            color: Colors.white,
                            fontStyle: FontStyle.normal,
                            fontWeight: FontWeight.w500,
                          ),
                        ),
                ),
              ),
              const SizedBox(height: 20),
              // 底部选项
              Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
                  TextButton(
                    onPressed: () {
                      // 处理注册账号
                    },
                    child: const Text(
                      '注册账号',
                      style: TextStyle(
                        color: Colors.black,
                        fontSize: 14,
                      ),
                    ),
                  ),
                  TextButton(
                    onPressed: () {
                      // 处理找回密码
                    },
                    child: const Text(
                      '忘记密码',
                      style: TextStyle(
                        color: Colors.black,
                        fontSize: 14,
                      ),
                    ),
                  ),
                ],
              ),
            ],
          ),
        ),
      ),
    );
  }

  // 构建输入框
  Widget _buildInputField({
    required TextEditingController controller,
    required String hintText,
    TextInputType? keyboardType,
    bool isPassword = false,
    bool? isPasswordVisible,
    Function(bool)? onVisibilityChanged,
    int? maxLength,
  }) {
    return TextField(
      controller: controller,
      keyboardType: keyboardType,
      obscureText: isPassword && !(isPasswordVisible ?? false),
      maxLength: maxLength,
      style: const TextStyle(fontSize: 16),
      decoration: InputDecoration(
        hintText: hintText,
        hintStyle: const TextStyle(color: Colors.black38),
        counterText: '',
        contentPadding: const EdgeInsets.symmetric(vertical: 10),
        enabledBorder: const UnderlineInputBorder(
          borderSide: BorderSide(color: Colors.black12),
        ),
        focusedBorder: const UnderlineInputBorder(
          borderSide: BorderSide(color: Color(0xFF07C160)),
        ),
        suffixIcon: isPassword
            ? IconButton(
                splashRadius: .1,
                icon: Icon(
                  isPasswordVisible ?? false
                      ? Icons.visibility_off
                      : Icons.visibility,
                  color: Colors.black45,
                ),
                onPressed: () {
                  onVisibilityChanged?.call(!(isPasswordVisible ?? false));
                },
              )
            : (controller.text.isNotEmpty
                ? IconButton(
                    splashRadius: 1,
                    icon: const Icon(Icons.clear, color: Colors.black45),
                    onPressed: () {
                      controller.clear();
                      setState(() {});
                    },
                  )
                : null),
      ),
      onChanged: (value) {
        setState(() {});
      },
    );
  }

  // 处理登录
  Future<void> _handleLogin() async {
    String phone = _phoneController.text;
    String password = _passwordController.text;

    if (phone.isEmpty) {
      _showToast('请输入手机号');
      return;
    }

    if (password.isEmpty) {
      _showToast('请输入密码');
      return;
    }

    setState(() {
      _isLoading = true;
    });

    try {
      print('=== 登录请求开始 ===');
      print('请求地址: ${HttpUtil.getInstance().baseUrl}/sso/doLogin');
      print('请求参数: {name: $phone, pwd: $password}');

      final response = await HttpUtil.getInstance().post(
        '/login',
        data: {
          'name': phone,
          'pwd': password,
        },
      );

      print('=== 响应信息 ===');
      print('状态码: ${response['code']}');
      print('响应数据: $response');

      if (response['code'] == 200) {
        print('登录成功，token: ${response['data']?['token']}');
        _showToast('登录成功');
        Navigator.pushReplacementNamed(context, '/home');
      } else {
        print('登录失败，错误信息: ${response['message']}');
        _showToast(response['message'] ?? '登录失败');
      }
    } catch (e, stackTrace) {
      print('=== 错误信息 ===');
      print('错误类型: ${e.runtimeType}');
      print('错误描述: $e');
      print('堆栈跟踪: $stackTrace');
      _showToast('网络请求失败，请稍后重试');
    } finally {
      print('=== 登录请求结束 ===');
      setState(() {
        _isLoading = false;
      });
    }
  }

  // 显示提示信息
  void _showToast(String message) {
    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(
        content: Text(message),
        duration: const Duration(seconds: 2),
      ),
    );
  }

  @override
  void dispose() {
    _phoneController.dispose();
    _passwordController.dispose();
    super.dispose();
  }
}
