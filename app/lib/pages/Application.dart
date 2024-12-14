// lib/pages/contacts_page.dart (通讯录页面)
import 'package:flutter/material.dart';

class ApplicationPage extends StatelessWidget {
  final List<Map<String, String>> _contacts = [
    {'name': '新的朋友', 'icon': '👥'},
    {'name': '群聊', 'icon': '👥'},
    {'name': '标签', 'icon': '🏷'},
    {'name': '公众号', 'icon': '📢'},
  ];

  ApplicationPage({super.key});

  @override
  Widget build(BuildContext context) {
    return ListView(
      children: [
        // 顶部功能项
        ..._contacts.map((contact) => ListTile(
          leading: Text(
            contact['icon']!,
            style: const TextStyle(fontSize: 24),
          ),
          title: Text(contact['name']!),
          onTap: () {
            // 处理点击事件
          },
        )),
        const Divider(height: 0),
        // 联系人列表
        ListView.builder(
          shrinkWrap: true,
          physics: const NeverScrollableScrollPhysics(),
          itemCount: 20,
          itemBuilder: (context, index) {
            return ListTile(
              leading: CircleAvatar(
                backgroundImage: NetworkImage(
                    'https://picsum.photos/50/50?random=$index'),
              ),
              title: Text('联系人 $index'),
              onTap: () {
                // 处理联系人点击
              },
            );
          },
        ),
      ],
    );
  }
}