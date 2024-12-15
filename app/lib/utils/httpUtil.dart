// lib/utils/http_util.dart
import 'package:dio/dio.dart';

class HttpUtil {
  static HttpUtil? _instance;
  late Dio _dio;

  // 私有构造函数
  HttpUtil._internal() {
    _dio = Dio(BaseOptions(
      baseUrl: 'https://sso.tecgui.cn',
      connectTimeout: Duration(milliseconds: 15000),
      receiveTimeout: Duration(milliseconds: 15000),
      headers: {
        'Content-Type': 'application/json',
      },
    ));

    // 添加拦截器
    _dio.interceptors.add(InterceptorsWrapper(
      onRequest: (options, handler) {
        // 这里可以添加token等
        handler.next(options);
      },
      onResponse: (response, handler) {
        handler.next(response);
      },
      onError: (error, handler) {
        handler.next(error);
      },
    ));
  }

  get baseUrl => 'https://sso.tecgui.cn';

  // 单例模式
  static HttpUtil getInstance() {
    _instance ??= HttpUtil._internal();
    return _instance!;
  }

  // 初始化
  static Future<void> init() async {
    getInstance();
  }

  // GET请求
  Future<dynamic> get(
      String path, {
        Map<String, dynamic>? params,
        Options? options,
        CancelToken? cancelToken,
      }) async {
    try {
      Response response = await _dio.get(
        path,
        queryParameters: params,
        options: options,
        cancelToken: cancelToken,
      );
      return response.data;
    } catch (e) {
      rethrow;
    }
  }

  // POST请求
  Future<dynamic> post(
      String path, {
        dynamic data,
        Map<String, dynamic>? params,
        Options? options,
        CancelToken? cancelToken,
      }) async {
    try {
      Response response = await _dio.post(
        path,
        data: data,
        queryParameters: params,
        options: options,
        cancelToken: cancelToken,
      );
      return response.data;
    } catch (e) {
      rethrow;
    }
  }
}