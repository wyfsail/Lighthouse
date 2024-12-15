// lib/pages/contacts_page.dart (通讯录页面)
import 'package:flutter/material.dart';
import 'package:flutter_swiper_null_safety/flutter_swiper_null_safety.dart';

class GridItem {
  final IconData icon;
  final String label;
  final Color color;
  final Function(BuildContext) onTap;

  GridItem({
    required this.icon,
    required this.label,
    required this.color,
    required this.onTap,
  });
}

class HomePage extends StatelessWidget {
  HomePage({super.key});

  // 添加轮播图数据
  final List<String> _bannerImages = [
    'https://via.placeholder.com/800x450/FF5733/FFFFFF',
    'https://via.placeholder.com/800x450/33FF57/FFFFFF',
    'https://via.placeholder.com/800x450/3357FF/FFFFFF',
    'https://via.placeholder.com/800x450/F333FF/FFFFFF',
  ];

  // 栅格选项配置
  final List<GridItem> _gridItems = [
    GridItem(
      icon: Icons.qr_code_scanner,
      label: '扫一扫',
      color: Color(0xFF26B0FF),
      onTap: _handleScan,
    ),
    GridItem(
      icon: Icons.payment,
      label: '付款',
      color: const Color(0xFF1BD692),
      onTap: (context) {
        // 处理付款
      },
    ),
    GridItem(
      icon: Icons.receipt_long,
      label: '账单',
      color: const Color(0xFFFF8F1F),
      onTap: (context) {
        // 处理账单
      },
    ),
    GridItem(
      icon: Icons.card_giftcard,
      label: '卡包',
      color: const Color(0xFFFF4F4F),
      onTap: (context) {
        // 处理卡包
      },
    ),
    GridItem(
      icon: Icons.local_mall,
      label: '商城',
      color: const Color(0xFF7A5BF5),
      onTap: (context) {
        // 处理商城
      },
    ),
    GridItem(
      icon: Icons.directions_bus,
      label: '出行',
      color: const Color(0xFFB44DFF),
      onTap: (context) {
        // 处理出行
      },
    ),
    GridItem(
      icon: Icons.movie,
      label: '视频',
      color: const Color(0xFFFF6666),
      onTap: (context) {
        // 处理视频号
      },
    ),
    GridItem(
      icon: Icons.more_horiz,
      label: '更多',
      color: const Color(0xFF2FB6E0),
      onTap: (context) {
        // 处理更多
      },
    ),
  ];

  // 添加静态方法处理回调
  static void _handleScan(BuildContext context) {
    // 处理扫一扫
  }

  @override
  Widget build(BuildContext context) {
    return SingleChildScrollView(
      child: Column(
        children: [
          // 轮播图
          Container(
            margin: const EdgeInsets.all(16),
            height: 200,
            child: Swiper(
              itemBuilder: (BuildContext context, int index) {
                return Container(
                  decoration: BoxDecoration(
                    borderRadius: BorderRadius.circular(8),
                    image: DecorationImage(
                      image: NetworkImage(_bannerImages[index]),
                      fit: BoxFit.cover,
                    ),
                  ),
                );
              },
              itemCount: _bannerImages.length,
              autoplay: true,
              duration: 300,
              autoplayDelay: 3000,
              pagination: const SwiperPagination(),
            ),
          ),
          // 添加栅格菜单
          Container(
            padding: const EdgeInsets.all(16),
            child: GridView.builder(
              shrinkWrap: true,
              physics: const NeverScrollableScrollPhysics(),
              gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
                crossAxisCount: 4, // 每行4个
                mainAxisSpacing: 16, // 垂直间距
                crossAxisSpacing: 16, // 水平间距
                childAspectRatio: 1, // 宽高比
              ),
              itemCount: _gridItems.length,
              itemBuilder: (context, index) {
                final item = _gridItems[index];
                return InkWell(
                  onTap: () => item.onTap(context),
                  child: Column(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      Container(
                        width: 50,
                        height: 50,
                        decoration: BoxDecoration(
                          color: item.color.withOpacity(0.1),
                          borderRadius: BorderRadius.circular(25),
                        ),
                        child: Icon(
                          item.icon,
                          color: item.color,
                          size: 28,
                        ),
                      ),
                      const SizedBox(height: 8),
                      Text(
                        item.label,
                        style: const TextStyle(
                          fontSize: 12,
                          color: Colors.black87,
                        ),
                      ),
                    ],
                  ),
                );
              },
            ),
          ),
        ],
      ),
    );
  }
}
