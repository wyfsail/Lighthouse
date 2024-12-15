class HttpConfig {
  static const String baseUrl = 'https://sso.tecgui.cn'; // 替换为你的实际接口地址
  static const int connectTimeout = 15000; // 连接超时时间（毫秒）
  static const int receiveTimeout = 15000; // 接收超时时间（毫秒）

  // API接口地址
  static const String login = '/sso/doLogin';
  static const String userInfo = '/api/user/info';
  // ... 其他接口地址
}
