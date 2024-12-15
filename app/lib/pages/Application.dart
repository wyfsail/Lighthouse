// lib/pages/Application.dart (应用列表页面)
import 'package:flutter/material.dart';

class ApplicationPage extends StatelessWidget {
  final List<Map<String, dynamic>> _applications = [
    {'name': '扫一扫', 'icon': '📷', 'color': Colors.blue},
    {'name': '摇一摇', 'icon': '📱', 'color': Colors.green},
    {'name': '看一看', 'icon': '👀', 'color': Colors.orange},
    {'name': '搜一搜', 'icon': '🔍', 'color': Colors.purple},
    {'name': '购物', 'icon': '🛒', 'color': Colors.red},
    {'name': '游戏', 'icon': '🎮', 'color': Colors.indigo},
    {'name': '小程序', 'icon': '📱', 'color': Colors.teal},
    {'name': '支付', 'icon': '💰', 'color': Colors.green},
  ];

  ApplicationPage({super.key});

  @override
  Widget build(BuildContext context) {
    return GridView.builder(
      padding: const EdgeInsets.all(16),
      gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
        crossAxisCount: 4, // 每行4个
        crossAxisSpacing: 16, // 横向间距
        mainAxisSpacing: 16, // 纵向间距
        childAspectRatio: 0.8, // 宽高比
      ),
      itemCount: _applications.length,
      itemBuilder: (context, index) {
        return Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Container(
              width: 50,
              height: 50,
              decoration: BoxDecoration(
                color: _applications[index]['color'].withOpacity(0.1),
                borderRadius: BorderRadius.circular(12),
              ),
              child: Center(
                child: Text(
                  _applications[index]['icon']!,
                  style: const TextStyle(fontSize: 24),
                ),
              ),
            ),
            const SizedBox(height: 8),
            Text(
              _applications[index]['name']!,
              style: const TextStyle(fontSize: 12),
            ),
          ],
        );
      },
    );
  }
}
