import 'package:app/utils/httpUtil.dart';
import 'package:flutter/material.dart';
import 'package:app/pages/Login.dart'; // 导入登录页面
import 'package:app/pages/MainPage.dart'; // 导入主页面

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await HttpUtil.init(); // 初始化HTTP工具
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'TECGUI',
      debugShowCheckedModeBanner: false, // 移除debug标签
      theme: ThemeData(
        splashColor: Colors.transparent,
        highlightColor: Colors.transparent,
        primaryColor: const Color(0xFF07C160), // 主题色设置为微信绿色
        scaffoldBackgroundColor: Colors.white,
        appBarTheme: const AppBarTheme(
          backgroundColor: Color(0xFFEDEDED), // AppBar背景色
          elevation: 0.5,
          titleTextStyle: TextStyle(
            color: Colors.black,
            fontSize: 16,
            fontWeight: FontWeight.w500,
          ),
          iconTheme: IconThemeData(color: Colors.black87),
        ),
        bottomNavigationBarTheme: const BottomNavigationBarThemeData(
          selectedItemColor: Color(0xFF07C160),
          unselectedItemColor: Colors.black87,
          selectedLabelStyle: TextStyle(fontSize: 12),
          unselectedLabelStyle: TextStyle(fontSize: 12),
        ),
      ),
      // 路由配置
      initialRoute: '/login', // 初始路由为登录页
      routes: {
        '/login': (context) => const LoginPage(),
        '/main': (context) => const MainPage(),
      },
      // 处理未定义的路由
      onUnknownRoute: (settings) {
        return MaterialPageRoute(
          builder: (context) => const Scaffold(
            body: Center(
              child: Text('页面不存在'),
            ),
          ),
        );
      },
      // 处理路由生成
      onGenerateRoute: (settings) {
        // 可以在这里处理需要传参的路由
        switch (settings.name) {
          case '/main':
            return MaterialPageRoute(
              builder: (context) => const MainPage(),
              settings: settings,
            );
          default:
            return null;
        }
      },
      // 处理路由观察
      navigatorObservers: [
        RouteObserver<PageRoute>(),
      ],
    );
  }
}

// 全局状态管理（可选）
class AppState extends ChangeNotifier {
  bool _isLoggedIn = false;
  String? _token;

  bool get isLoggedIn => _isLoggedIn;
  String? get token => _token;

  void login(String token) {
    _isLoggedIn = true;
    _token = token;
    notifyListeners();
  }

  void logout() {
    _isLoggedIn = false;
    _token = null;
    notifyListeners();
  }
}

// 全局Key（可选）
// class GlobalKey {
//   static final navigatorKey = GlobalKey<NavigatorState>();
//   static final scaffoldKey = GlobalKey<ScaffoldState>();
// }

// 全局配置（可选）
class AppConfig {
  static const String appName = '微信';
  static const String version = '1.0.0';

  // API配置
  static const String apiHost = 'https://sso.tecgui.cn';
  static const int connectTimeout = 15000;
  static const int receiveTimeout = 15000;

  // 缓存配置
  static const String tokenKey = 'token';
  static const String userInfoKey = 'userInfo';

  // 主题颜色
  static const Color primaryColor = Color(0xFF07C160);
  static const Color backgroundColor = Color(0xFFEDEDED);
  static const Color textColor = Colors.black87;
}

// 全局工具类（可选）
class Utils {
  // 显示提示
  static void showToast(BuildContext context, String message) {
    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(
        content: Text(message),
        duration: const Duration(seconds: 2),
      ),
    );
  }

  // 显示加载对话框
  static void showLoading(BuildContext context) {
    showDialog(
      context: context,
      barrierDismissible: false,
      builder: (context) => const Center(
        child: CircularProgressIndicator(
          valueColor: AlwaysStoppedAnimation<Color>(AppConfig.primaryColor),
        ),
      ),
    );
  }

  // 隐藏加载对话框
  static void hideLoading(BuildContext context) {
    Navigator.pop(context);
  }

  // 显示确认对话框
  static Future<bool?> showConfirmDialog(
      BuildContext context,
      String title,
      String content,
      ) {
    return showDialog<bool>(
      context: context,
      builder: (context) => AlertDialog(
        title: Text(title),
        content: Text(content),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(context, false),
            child: const Text('取消'),
          ),
          TextButton(
            onPressed: () => Navigator.pop(context, true),
            child: const Text('确定'),
          ),
        ],
      ),
    );
  }
}