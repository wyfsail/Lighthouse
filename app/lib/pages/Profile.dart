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
          decoration: BoxDecoration(
            color: Colors.white,
            // 添加微弱阴影
            boxShadow: [
              BoxShadow(
                color: Colors.grey.withOpacity(0.1),
                spreadRadius: 1,
                blurRadius: 2,
              ),
            ],
          ),
          child: const Row(
            children: [
              // 头像添加边框
              CircleAvatar(
                radius: 32,
                backgroundColor: Colors.blue,
                child: CircleAvatar(
                  radius: 30,
                  backgroundImage: NetworkImage('https://picsum.photos/60/60'),
                ),
              ),
              SizedBox(width: 16),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Text(
                      '用户名',
                      style: TextStyle(
                        fontSize: 20,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                    SizedBox(height: 6),
                    Text(
                      'UID：wxid_123456',
                      style: TextStyle(
                        fontSize: 14,
                        color: Colors.grey,
                      ),
                    ),
                  ],
                ),
              ),
              Icon(Icons.qr_code, color: Colors.blue, size: 28),
              SizedBox(width: 12),
              Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
            ],
          ),
        ),

        // 使用自定义方法创建功能组
        _buildFunctionGroup([
          _buildListTile(Icons.payment, '支付', color: Colors.green),
        ]),

        _buildFunctionGroup([
          _buildListTile(Icons.favorite_border, '收藏', color: Colors.red),
          _buildListTile(Icons.photo_album_outlined, '朋友圈',
              color: Colors.orange),
          _buildListTile(Icons.card_giftcard, '卡包', color: Colors.purple),
          _buildListTile(Icons.emoji_emotions_outlined, '表情',
              color: Colors.amber),
        ]),

        _buildFunctionGroup([
          _buildListTile(Icons.settings, '设置', color: Colors.grey),
        ]),
      ],
    );
  }

  Widget _buildFunctionGroup(List<Widget> children) {
    return Container(
      margin: const EdgeInsets.symmetric(vertical: 8),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(8),
        boxShadow: [
          BoxShadow(
            color: Colors.grey.withOpacity(0.1),
            spreadRadius: 1,
            blurRadius: 2,
          ),
        ],
      ),
      child: Column(
        children: children,
      ),
    );
  }

  Widget _buildListTile(IconData icon, String title, {Color? color}) {
    return ListTile(
      leading: Icon(icon, color: color ?? Colors.grey),
      title: Text(
        title,
        style: const TextStyle(
          fontSize: 16,
          fontWeight: FontWeight.w500,
        ),
      ),
      trailing:
          const Icon(Icons.arrow_forward_ios, size: 16, color: Colors.grey),
    );
  }
}
