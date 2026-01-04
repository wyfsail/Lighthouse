// lib/pages/main_page.dart
import 'package:flutter/material.dart';
import 'Home.dart';
import 'Application.dart';
import 'Message.dart';
import 'Profile.dart';
import 'ScanPage.dart';
import 'PostEditorPage.dart';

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
      label: '首页',
    ),
    const BottomNavigationBarItem(
      icon: Icon(Icons.contact_page_outlined),
      activeIcon: Icon(Icons.contact_page),
      label: '应用',
    ),
    const BottomNavigationBarItem(
      icon: Icon(Icons.explore_outlined),
      activeIcon: Icon(Icons.explore),
      label: '消息',
    ),
    const BottomNavigationBarItem(
      icon: Icon(Icons.person_outline),
      activeIcon: Icon(Icons.person),
      label: '我的',
    ),
  ];

  // 顶部标题
  final List<String> _titles = ['TECGUI', '应用', '消息', '我'];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      // 顶部AppBar
      appBar: _currentIndex == 3
          ? AppBar(
              backgroundColor: const Color(0xFFEDEDED),
              elevation: 0.5,
              // 不显示标题和操作按钮
            )
          : AppBar(
              backgroundColor: const Color(0xFFEDEDED),
              elevation: 0.5,
              centerTitle: true,
              title: Text(
                _titles[_currentIndex],
                style: const TextStyle(color: Colors.black, fontSize: 16),
              ),
              actions: [
                // 搜索按钮
                IconButton(
                  icon: const Icon(Icons.search, color: Colors.black87),
                  splashRadius: 0.01,
                  splashColor: Colors.transparent,
                  highlightColor: Colors.transparent,
                  onPressed: () {
                    // 处理搜索
                  },
                ),
                // 添加按钮
                Theme(
                  data: Theme.of(context).copyWith(
                    splashColor: Colors.transparent,
                    highlightColor: Colors.transparent,
                  ),
                  child: PopupMenuButton(
                    icon: const Icon(Icons.add_circle_outline,
                        color: Colors.black87),
                    offset: const Offset(0, 50),
                    itemBuilder: (context) => [
                      const PopupMenuItem(
                        value: 'post',
                        child: Row(
                          children: [
                            Icon(Icons.edit, size: 18),
                            SizedBox(width: 8),
                            Text('发布帖子'),
                          ],
                        ),
                      ),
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
                        case 'post':
                          Navigator.push(
                            context,
                            MaterialPageRoute(
                                builder: (context) => const PostEditorPage()),
                          );
                          break;
                        case 'scan':
                          Navigator.push(
                            context,
                            MaterialPageRoute(
                                builder: (context) => const ScanPage()),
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
      bottomNavigationBar: BottomNavigationBar(
        currentIndex: _currentIndex,
        backgroundColor: const Color(0xFFEDEDED),
        type: BottomNavigationBarType.fixed,
        selectedItemColor: const Color(0xFF07C160),
        unselectedItemColor: Colors.black87,
        items: _bottomItems,
        onTap: (index) {
          setState(() {
            _currentIndex = index;
          });
        },
      ),
    );
  }
}
