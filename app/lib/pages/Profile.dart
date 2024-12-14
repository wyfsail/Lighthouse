import 'package:flutter/material.dart';

// lib/pages/profile_page.dart (我的页面)
class ProfilePage extends StatelessWidget {
  const ProfilePage({super.key});

  @override
  Widget build(BuildContext context) {
    return ListView(
      children: [
        // 个人信息卡片
        Container(
          padding: const EdgeInsets.symmetric(vertical: 20, horizontal: 16),
          child: const Row(
            children: [
              CircleAvatar(
                radius: 30,
                backgroundImage: NetworkImage('https://picsum.photos/60/60'),
              ),
              SizedBox(width: 16),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Text(
                      '用户名',
                      style: TextStyle(
                        fontSize: 18,
                        fontWeight: FontWeight.w500,
                      ),
                    ),
                    SizedBox(height: 4),
                    Text(
                      '微信号：wxid_123456',
                      style: TextStyle(
                        fontSize: 14,
                        color: Colors.grey,
                      ),
                    ),
                  ],
                ),
              ),
              Icon(Icons.qr_code, color: Colors.grey),
              SizedBox(width: 10),
              Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
            ],
          ),
        ),
        Divider(height: 10, thickness: 10, color: Colors.grey[100]),
        // 功能列表
        const ListTile(
          leading: Icon(Icons.payment, color: Colors.grey),
          title: Text('支付'),
          trailing: Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
        ),
        Divider(height: 10, thickness: 10, color: Colors.grey[100]),
        const ListTile(
          leading: Icon(Icons.favorite_border, color: Colors.grey),
          title: Text('收藏'),
          trailing: Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
        ),
        const Divider(height: 0.5),
        const ListTile(
          leading: Icon(Icons.photo_album_outlined, color: Colors.grey),
          title: Text('朋友圈'),
          trailing: Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
        ),
        const Divider(height: 0.5),
        const ListTile(
          leading: Icon(Icons.card_giftcard, color: Colors.grey),
          title: Text('卡包'),
          trailing: Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
        ),
        const Divider(height: 0.5),
        const ListTile(
          leading: Icon(Icons.emoji_emotions_outlined, color: Colors.grey),
          title: Text('表情'),
          trailing: Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
        ),
        Divider(height: 10, thickness: 10, color: Colors.grey[100]),
        const ListTile(
          leading: Icon(Icons.settings, color: Colors.grey),
          title: Text('设置'),
          trailing: Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
        ),
      ],
    );
  }
}