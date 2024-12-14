class HttpConfig {
  static const String baseUrl = 'https://api.example.com'; // 替换为你的实际接口地址
  static const int connectTimeout = 15000; // 连接超时时间（毫秒）
  static const int receiveTimeout = 15000; // 接收超时时间（毫秒）

  // API接口地址
  static const String login = '/api/login';
  static const String userInfo = '/api/user/info';
  // ... 其他接口地址
}
