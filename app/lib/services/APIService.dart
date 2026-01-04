import '../utils/httpUtil.dart';
import '../config/httpConfig.dart';

class ApiService {
  static final HttpUtil _http = HttpUtil.getInstance();

  // 登录
  static Future<Map<String, dynamic>> login(String username, String password) async {
    try {
      final response = await _http.post(
        HttpConfig.login,
        data: {
          'username': username,
          'password': password,
        },
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // 获取用户信息
  static Future<Map<String, dynamic>> getUserInfo() async {
    try {
      final response = await _http.get(HttpConfig.userInfo);
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // ==================== AI 相关接口 ====================
  
  // 生成单个标题
  static Future<Map<String, dynamic>> generateTitle(String content) async {
    try {
      final response = await _http.post(
        HttpConfig.aiGenerateTitle,
        data: {'content': content},
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // 生成多个标题
  static Future<Map<String, dynamic>> generateMultipleTitles(String content) async {
    try {
      final response = await _http.post(
        HttpConfig.aiGenerateMultipleTitles,
        data: {'content': content},
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // 润色内容
  static Future<Map<String, dynamic>> polishContent(String content) async {
    try {
      final response = await _http.post(
        HttpConfig.aiPolishContent,
        data: {'content': content},
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // 扩写内容
  static Future<Map<String, dynamic>> expandContent(String content) async {
    try {
      final response = await _http.post(
        HttpConfig.aiExpandContent,
        data: {'content': content},
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // ==================== 帖子相关接口 ====================
  
  // 发布帖子
  static Future<Map<String, dynamic>> addPage({
    required String title,
    required String content,
    required String type,
    String? topic,
  }) async {
    try {
      final response = await _http.post(
        HttpConfig.addPage,
        data: {
          'title': title,
          'content': content,
          'type': type,
          if (topic != null && topic.isNotEmpty) 'topic': topic,
        },
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // 获取帖子分类列表
  static Future<Map<String, dynamic>> getPageTypeList() async {
    try {
      final response = await _http.get(HttpConfig.pageTypeList);
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // ==================== 消息通知相关接口 ====================
  
  // 获取我的消息列表
  static Future<Map<String, dynamic>> getMyMessageList() async {
    try {
      final response = await _http.get(HttpConfig.myMessageList);
      return response;
    } catch (e) {
      rethrow;
    }
  }

  // 获取最新通知公告（移动端）
  static Future<Map<String, dynamic>> getLatestAnnouncements({int limit = 10}) async {
    try {
      final response = await _http.get(
        HttpConfig.latestAnnouncements,
        queryParameters: {'limit': limit},
      );
      return response;
    } catch (e) {
      rethrow;
    }
  }
}