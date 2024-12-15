// lib/pages/Message.dart (消息页面)
import 'package:flutter/material.dart';

class MessagePage extends StatelessWidget {
  final List<Map<String, dynamic>> _messages = [
    {
      'name': '公告',
      'avatar': 'https://picsum.photos/50/50?random=1',
      'message': '欢迎使用TECGUI',
      'time': '下午 3:45',
    },
    {
      'name': '通知',
      'avatar': 'https://picsum.photos/50/50?random=2',
      'message': '您有一个文件待接收',
      'time': '上午 11:30',
    }
  ];

  MessagePage({super.key});

  @override
  Widget build(BuildContext context) {
    return ListView(
      children: [
        // 搜索栏
        Padding(
          padding: const EdgeInsets.all(8.0),
          child: Container(
            decoration: BoxDecoration(
              color: Colors.grey[200],
              borderRadius: BorderRadius.circular(6),
            ),
            child: const TextField(
              decoration: InputDecoration(
                hintText: '搜索',
                prefixIcon: Icon(Icons.search),
                border: InputBorder.none,
                contentPadding: EdgeInsets.symmetric(vertical: 8),
              ),
            ),
          ),
        ),
        // 消息列表
        ..._messages.map((message) => ListTile(
              leading: CircleAvatar(
                backgroundImage: NetworkImage(message['avatar']),
              ),
              title: Text(message['name']),
              subtitle: Text(
                message['message'],
                maxLines: 1,
                overflow: TextOverflow.ellipsis,
              ),
              trailing: Text(
                message['time'],
                style: TextStyle(color: Colors.grey[500], fontSize: 12),
              ),
              onTap: () {
                // 处理消息点击
              },
            )),
        // 模拟更多消息
        ListView.builder(
          shrinkWrap: true,
          physics: const NeverScrollableScrollPhysics(),
          itemCount: 10,
          itemBuilder: (context, index) {
            return ListTile(
              leading: CircleAvatar(
                backgroundImage: NetworkImage(
                    'https://picsum.photos/50/50?random=${index + 10}'),
              ),
              title: Text('联系人 ${index + 1}'),
              subtitle: Text('最新消息 ${index + 1}'),
              trailing: Text(
                '下午 ${index + 1}:00',
                style: TextStyle(color: Colors.grey[500], fontSize: 12),
              ),
              onTap: () {
                // 处理消息点击
              },
            );
          },
        ),
      ],
    );
  }
}
