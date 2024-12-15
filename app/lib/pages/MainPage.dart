// lib/pages/main_page.dart
import 'package:flutter/material.dart';
import 'Home.dart';
import 'Application.dart';
import 'Message.dart';
import 'Profile.dart';
import 'ScanPage.dart';

class MainPage extends StatefulWidget {
  const MainPage({super.key});

  @override
  _MainPageState createState() => _MainPageState();
}

class _MainPageState extends State<MainPage> {
  int _currentIndex = 0;

  // 页面列表
  final List<Widget> _pages = [
    HomePage(),
    ApplicationPage(),
    MessagePage(),
    const ProfilePage(),
  ];

  // 底部导航项配置
  final List<BottomNavigationBarItem> _bottomItems = [
    const BottomNavigationBarItem(
      icon: Icon(Icons.chat_bubble_outline),
      activeIcon: Icon(Icons.chat_bubble),
      label: '微信',
    ),
    const BottomNavigationBarItem(
      icon: Icon(Icons.contact_page_outlined),
      activeIcon: Icon(Icons.contact_page),
      label: '通讯录',
    ),
    const BottomNavigationBarItem(
      icon: Icon(Icons.explore_outlined),
      activeIcon: Icon(Icons.explore),
      label: '发现',
    ),
    const BottomNavigationBarItem(
      icon: Icon(Icons.person_outline),
      activeIcon: Icon(Icons.person),
      label: '我',
    ),
  ];

  // 顶部标题
  final List<String> _titles = ['微信', '通讯录', '发现', '我'];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: const Color(0xFFF7F7F7),
      // 顶部AppBar
      appBar: AppBar(
        backgroundColor: const Color(0xFFEDEDED),
        elevation: 0.5,
        title: Text(
          _titles[_currentIndex],
          style: const TextStyle(color: Colors.black, fontSize: 16),
        ),
        actions: [
          // 搜索按钮
          IconButton(
            icon: const Icon(Icons.search, color: Colors.black87),
            onPressed: () {
              // 处理搜索
            },
          ),
          // 添加按钮
          PopupMenuButton(
            icon: const Icon(Icons.add_circle_outline, color: Colors.black87),
            offset: const Offset(0, 50),
            itemBuilder: (context) => [
              const PopupMenuItem(
                value: 'group_chat',
                child: Text('发起群聊'),
              ),
              const PopupMenuItem(
                value: 'add_friend',
                child: Text('添加朋友'),
              ),
              const PopupMenuItem(
                value: 'scan',
                child: Text('扫一扫'),
              ),
              const PopupMenuItem(
                value: 'payment',
                child: Text('收付款'),
              ),
            ],
            onSelected: (value) {
              // 处理菜单项选择
              switch (value) {
                case 'scan':
                  Navigator.push(
                    context,
                    MaterialPageRoute(builder: (context) => const ScanPage()),
                  );
                  break;
                case 'group_chat':
                  // 处理发起群聊
                  break;
                case 'add_friend':
                  // 处理添加朋友
                  break;
                case 'payment':
                  // 处理收付款
                  break;
              }
            },
          ),
          const SizedBox(width: 10),
        ],
      ),

      // 页面主体
      body: IndexedStack(
        index: _currentIndex,
        children: _pages,
      ),

      // 底部导航栏
      bottomNavigationBar: Theme(
        data: ThemeData(
          splashColor: Colors.transparent,
          highlightColor: Colors.transparent,
        ),
        child: BottomNavigationBar(
          currentIndex: _currentIndex,
          type: BottomNavigationBarType.fixed,
          selectedItemColor: const Color(0xFF07C160),
          backgroundColor: const Color(0xFFEDEDED),
          unselectedItemColor: Colors.black87,
          selectedFontSize: 12.0,
          unselectedFontSize: 12.0,
          items: _bottomItems,
          onTap: (index) {
            setState(() {
              _currentIndex = index;
            });
          },
        ),
      ),
    );
  }
}
