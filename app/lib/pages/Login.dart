import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

class LoginPage extends StatefulWidget {
  const LoginPage({super.key});

  @override
  _LoginPageState createState() => _LoginPageState();
}

class _LoginPageState extends State<LoginPage> {
  final TextEditingController _phoneController = TextEditingController();
  final TextEditingController _passwordController = TextEditingController();
  bool _isPasswordVisible = false;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.white,
      // 自定义AppBar
      appBar: AppBar(
        backgroundColor: Colors.transparent,
        elevation: 0,
        systemOverlayStyle: SystemUiOverlayStyle.dark,
        leading: IconButton(
          icon: const Icon(Icons.close, color: Colors.black87),
          onPressed: () {
            Navigator.pop(context);
          },
        ),
        actions: [
          TextButton(
            onPressed: () {
              // 处理帮助按钮点击
            },
            child: const Text(
              '帮助',
              style: TextStyle(color: Colors.black87, fontSize: 16),
            ),
          ),
        ],
      ),
      body: SingleChildScrollView(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 30),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const SizedBox(height: 40),
              // 微信Logo
              Center(
                child: Container(
                  width: 80,
                  height: 80,
                  decoration: BoxDecoration(
                    color: const Color(0xFF07C160),
                    borderRadius: BorderRadius.circular(16),
                  ),
                  child: const Icon(
                    Icons.wechat,
                    size: 50,
                    color: Colors.white,
                  ),
                ),
              ),
              const SizedBox(height: 40),
              // 手机号输入框
              _buildInputField(
                controller: _phoneController,
                hintText: '手机号',
                keyboardType: TextInputType.phone,
                maxLength: 11,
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
              SizedBox(
                width: double.infinity,
                height: 44,
                child: ElevatedButton(
                  onPressed: _handleLogin,
                  style: ElevatedButton.styleFrom(
                    backgroundColor: const Color(0xFF07C160),
                    shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(4),
                    ),
                  ),
                  child: const Text(
                    '登录',
                    style: TextStyle(
                      fontSize: 17,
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
                      // 处理短信验证码登录
                    },
                    child: const Text(
                      '用短信验证码登录',
                      style: TextStyle(
                        color: Color(0xFF576B95),
                        fontSize: 14,
                      ),
                    ),
                  ),
                  TextButton(
                    onPressed: () {
                      // 处理找回密码
                    },
                    child: const Text(
                      '找回密码',
                      style: TextStyle(
                        color: Color(0xFF576B95),
                        fontSize: 14,
                      ),
                    ),
                  ),
                ],
              ),
              const SizedBox(height: 60),
              // 其他登录方式
              Center(
                child: Column(
                  children: [
                    const Text(
                      '其他登录方式',
                      style: TextStyle(
                        color: Colors.black45,
                        fontSize: 13,
                      ),
                    ),
                    const SizedBox(height: 20),
                    Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        _buildLoginMethod(Icons.person_outline, '微信号登录'),
                        const SizedBox(width: 50),
                        _buildLoginMethod(Icons.qr_code_scanner, '扫码登录'),
                      ],
                    ),
                  ],
                ),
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
        counterText: '', // 隐藏字符计数器
        enabledBorder: const UnderlineInputBorder(
          borderSide: BorderSide(color: Colors.black12),
        ),
        focusedBorder: const UnderlineInputBorder(
          borderSide: BorderSide(color: Color(0xFF07C160)),
        ),
        suffixIcon: isPassword
            ? IconButton(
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

  // 构建其他登录方式按钮
  Widget _buildLoginMethod(IconData icon, String label) {
    return GestureDetector(
      onTap: () {
        // 处理其他登录方式点击
      },
      child: Column(
        children: [
          Icon(
            icon,
            size: 28,
            color: Colors.black45,
          ),
          const SizedBox(height: 8),
          Text(
            label,
            style: const TextStyle(
              fontSize: 12,
              color: Colors.black45,
            ),
          ),
        ],
      ),
    );
  }

  // 处理登录
  void _handleLogin() {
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

    // TODO: 实现登录逻辑
    print('手机号: $phone');
    print('密码: $password');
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
