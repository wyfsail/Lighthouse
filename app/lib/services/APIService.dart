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
}