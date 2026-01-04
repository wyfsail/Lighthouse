class HttpConfig {
  static const String baseUrl = 'https://sso.tecgui.cn'; // 替换为你的实际接口地址
  static const int connectTimeout = 15000; // 连接超时时间（毫秒）
  static const int receiveTimeout = 15000; // 接收超时时间（毫秒）

  // API接口地址
  static const String login = '/sso/doLogin';
  static const String userInfo = '/api/user/info';
  
  // AI 接口
  static const String aiGenerateTitle = '/ai/generate/title';
  static const String aiGenerateMultipleTitles = '/ai/generate/title/multiple';
  static const String aiPolishContent = '/ai/generate/polish/content';
  static const String aiExpandContent = '/ai/generate/expand/content';
  
  // 帖子接口
  static const String addPage = '/app/page/add';
  static const String pageTypeList = '/app/page/type/list';
  
  // 消息通知接口
  static const String myMessageList = '/message/my/list';
  static const String latestAnnouncements = '/sys/announcement/latest';
  // ... 其他接口地址
}
