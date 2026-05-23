// lib/pages/RelaxSpace.dart (减压空间主页面)
import 'package:flutter/material.dart';
import 'package:carousel_slider/carousel_slider.dart';
import 'relax/TreeHolePage.dart';
import 'relax/MeditationPage.dart';
import 'relax/PsychTestPage.dart';
import 'relax/RelaxGamePage.dart';
import 'relax/MoodDiaryPage.dart';
import 'relax/BreathingExercisePage.dart';

class RelaxSpacePage extends StatefulWidget {
  const RelaxSpacePage({super.key});

  @override
  State<RelaxSpacePage> createState() => _RelaxSpacePageState();
}

class _RelaxSpacePageState extends State<RelaxSpacePage> with SingleTickerProviderStateMixin {
  String _selectedMood = '';
  int _currentCarouselIndex = 0;
  late AnimationController _animationController;

  final List<Map<String, dynamic>> _moods = [
    {'emoji': '😊', 'label': '开心', 'color': Color(0xFFFFD93D)},
    {'emoji': '😐', 'label': '平淡', 'color': Color(0xFFB8B8B8)},
    {'emoji': '😔', 'label': '低落', 'color': Color(0xFF6C91C2)},
    {'emoji': '😠', 'label': '烦躁', 'color': Color(0xFFE74C3C)},
    {'emoji': '😭', 'label': '痛苦', 'color': Color(0xFF8E44AD)},
  ];

  final List<Map<String, dynamic>> _features = [
    {
      'icon': '💬',
      'label': '树洞倾诉',
      'desc': '说出你的心里话',
      'color': Color(0xFFFF9EAA),
      'page': TreeHolePage(),
    },
    {
      'icon': '🎵',
      'label': '音乐广场',
      'desc': '让音乐治愈心灵',
      'color': Color(0xFFB693FE),
      'page': null,
    },
    {
      'icon': '🌿',
      'label': '呼吸冥想',
      'desc': '深呼吸，放松身心',
      'color': Color(0xFF95E1D3),
      'page': BreathingExercisePage(),
    },
    {
      'icon': '🤖',
      'label': 'AI 陪伴',
      'desc': 'AI陪你聊天解闷',
      'color': Color(0xFFFF8383),
      'page': null,
    },
    {
      'icon': '📝',
      'label': '心理测试',
      'desc': '了解真实的自己',
      'color': Color(0xFFFDBF60),
      'page': PsychTestPage(),
    },
    {
      'icon': '🔊',
      'label': '白噪音',
      'desc': '沉浸式放松体验',
      'color': Color(0xFFBEE5D3),
      'page': null,
    },
    {
      'icon': '🪵',
      'label': '电子木鱼',
      'desc': '功德+1',
      'color': Color(0xFFD4A5A5),
      'page': null,
    },
    {
      'icon': '🎮',
      'label': '解压游戏',
      'desc': '轻松小游戏',
      'color': Color(0xFFA8D8EA),
      'page': RelaxGamePage(),
    },
  ];

  final List<Map<String, dynamic>> _dailyTips = [
    {
      'title': '今日心语',
      'content': '每一次深呼吸，都是与自己和解的机会 🌸',
      'image': 'https://via.placeholder.com/400x200/FFC0CB/FFFFFF?text=Daily+Quote'
    },
    {
      'title': '心理小贴士',
      'content': '当感到压力时，试着做5分钟的冥想练习 🧘',
      'image': 'https://via.placeholder.com/400x200/87CEEB/FFFFFF?text=Meditation+Tips'
    },
    {
      'title': '今日推荐',
      'content': '听听大自然的声音，让心灵回归平静 🍃',
      'image': 'https://via.placeholder.com/400x200/90EE90/FFFFFF?text=Nature+Sounds'
    },
  ];

  @override
  void initState() {
    super.initState();
    _animationController = AnimationController(
      vsync: this,
      duration: const Duration(seconds: 2),
    )..repeat();
  }

  @override
  void dispose() {
    _animationController.dispose();
    super.dispose();
  }

  Widget _buildMoodSelector() {
    return Container(
      padding: const EdgeInsets.all(20),
      decoration: BoxDecoration(
        gradient: LinearGradient(
          begin: Alignment.topLeft,
          end: Alignment.bottomRight,
          colors: [
            Color(0xFFF093FB).withOpacity(0.3),
            Color(0xFFF5576C).withOpacity(0.3),
          ],
        ),
        borderRadius: BorderRadius.circular(20),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Row(
            children: [
              Text(
                'Hi, 朋友 ',
                style: TextStyle(
                  fontSize: 24,
                  fontWeight: FontWeight.bold,
                ),
              ),
              Text(
                '👋',
                style: TextStyle(fontSize: 24),
              ),
            ],
          ),
          const SizedBox(height: 8),
          Text(
            '今天心情怎么样？',
            style: TextStyle(
              fontSize: 16,
              color: Colors.black87,
            ),
          ),
          const SizedBox(height: 16),
          Row(
            mainAxisAlignment: MainAxisAlignment.spaceAround,
            children: _moods.map((mood) {
              final isSelected = _selectedMood == mood['label'];
              return GestureDetector(
                onTap: () {
                  setState(() {
                    _selectedMood = mood['label'];
                  });
                  _onMoodSelected(mood['label']);
                },
                child: AnimatedContainer(
                  duration: const Duration(milliseconds: 300),
                  padding: const EdgeInsets.all(8),
                  decoration: BoxDecoration(
                    color: isSelected
                        ? mood['color'].withOpacity(0.3)
                        : Colors.transparent,
                    borderRadius: BorderRadius.circular(12),
                    border: Border.all(
                      color: isSelected
                          ? mood['color']
                          : Colors.transparent,
                      width: 2,
                    ),
                  ),
                  child: Column(
                    children: [
                      Text(
                        mood['emoji'],
                        style: TextStyle(
                          fontSize: isSelected ? 36 : 32,
                        ),
                      ),
                      const SizedBox(height: 4),
                      Text(
                        mood['label'],
                        style: TextStyle(
                          fontSize: 12,
                          fontWeight: isSelected
                              ? FontWeight.bold
                              : FontWeight.normal,
                        ),
                      ),
                    ],
                  ),
                ),
              );
            }).toList(),
          ),
        ],
      ),
    );
  }

  Widget _buildFeatureGrid() {
    return Container(
      padding: const EdgeInsets.symmetric(vertical: 16),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: 16),
            child: Row(
              children: [
                Container(
                  width: 4,
                  height: 20,
                  decoration: BoxDecoration(
                    color: Color(0xFFFF6B9D),
                    borderRadius: BorderRadius.circular(2),
                  ),
                ),
                const SizedBox(width: 8),
                Text(
                  '功能探索',
                  style: TextStyle(
                    fontSize: 18,
                    fontWeight: FontWeight.bold,
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 16),
          GridView.builder(
            shrinkWrap: true,
            physics: const NeverScrollableScrollPhysics(),
            padding: const EdgeInsets.symmetric(horizontal: 16),
            gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
              crossAxisCount: 3,
              crossAxisSpacing: 16,
              mainAxisSpacing: 16,
              childAspectRatio: 0.85,
            ),
            itemCount: _features.length,
            itemBuilder: (context, index) {
              final feature = _features[index];
              return _buildFeatureCard(feature);
            },
          ),
        ],
      ),
    );
  }

  Widget _buildFeatureCard(Map<String, dynamic> feature) {
    return GestureDetector(
      onTap: () {
        if (feature['page'] != null) {
          Navigator.push(
            context,
            MaterialPageRoute(builder: (context) => feature['page']),
          );
        } else {
          _showComingSoonDialog(feature['label']);
        }
      },
      child: Container(
        decoration: BoxDecoration(
          gradient: LinearGradient(
            begin: Alignment.topLeft,
            end: Alignment.bottomRight,
            colors: [
              feature['color'].withOpacity(0.8),
              feature['color'].withOpacity(0.6),
            ],
          ),
          borderRadius: BorderRadius.circular(16),
          boxShadow: [
            BoxShadow(
              color: feature['color'].withOpacity(0.3),
              blurRadius: 8,
              offset: const Offset(0, 4),
            ),
          ],
        ),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text(
              feature['icon'],
              style: const TextStyle(fontSize: 40),
            ),
            const SizedBox(height: 8),
            Text(
              feature['label'],
              style: const TextStyle(
                fontSize: 14,
                fontWeight: FontWeight.bold,
                color: Colors.white,
              ),
            ),
            const SizedBox(height: 4),
            Padding(
              padding: const EdgeInsets.symmetric(horizontal: 8),
              child: Text(
                feature['desc'],
                textAlign: TextAlign.center,
                style: const TextStyle(
                  fontSize: 10,
                  color: Colors.white70,
                ),
                maxLines: 2,
                overflow: TextOverflow.ellipsis,
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildDailyCarousel() {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        Padding(
          padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
          child: Row(
            children: [
              Container(
                width: 4,
                height: 20,
                decoration: BoxDecoration(
                  color: Color(0xFF6C5CE7),
                  borderRadius: BorderRadius.circular(2),
                ),
              ),
              const SizedBox(width: 8),
              Text(
                '每日精选',
                style: TextStyle(
                  fontSize: 18,
                  fontWeight: FontWeight.bold,
                ),
              ),
            ],
          ),
        ),
        CarouselSlider(
          options: CarouselOptions(
            height: 160,
            autoPlay: true,
            autoPlayInterval: const Duration(seconds: 5),
            enlargeCenterPage: true,
            onPageChanged: (index, reason) {
              setState(() {
                _currentCarouselIndex = index;
              });
            },
          ),
          items: _dailyTips.map((tip) {
            return Container(
              margin: const EdgeInsets.symmetric(horizontal: 5),
              decoration: BoxDecoration(
                borderRadius: BorderRadius.circular(16),
                gradient: LinearGradient(
                  begin: Alignment.topLeft,
                  end: Alignment.bottomRight,
                  colors: [
                    Color(0xFF667eea),
                    Color(0xFF764ba2),
                  ],
                ),
                boxShadow: [
                  BoxShadow(
                    color: Color(0xFF667eea).withOpacity(0.3),
                    blurRadius: 8,
                    offset: const Offset(0, 4),
                  ),
                ],
              ),
              child: Stack(
                children: [
                  Positioned(
                    top: 0,
                    right: 0,
                    child: Container(
                      padding: const EdgeInsets.symmetric(
                        horizontal: 12,
                        vertical: 4,
                      ),
                      decoration: BoxDecoration(
                        color: Colors.white.withOpacity(0.2),
                        borderRadius: const BorderRadius.only(
                          topRight: Radius.circular(16),
                          bottomLeft: Radius.circular(16),
                        ),
                      ),
                      child: Text(
                        tip['title'],
                        style: const TextStyle(
                          color: Colors.white,
                          fontSize: 12,
                          fontWeight: FontWeight.bold,
                        ),
                      ),
                    ),
                  ),
                  Center(
                    child: Padding(
                      padding: const EdgeInsets.all(20),
                      child: Text(
                        tip['content'],
                        textAlign: TextAlign.center,
                        style: const TextStyle(
                          color: Colors.white,
                          fontSize: 16,
                          height: 1.5,
                        ),
                      ),
                    ),
                  ),
                ],
              ),
            );
          }).toList(),
        ),
        const SizedBox(height: 8),
        Row(
          mainAxisAlignment: MainAxisAlignment.center,
          children: _dailyTips.asMap().entries.map((entry) {
            return Container(
              width: _currentCarouselIndex == entry.key ? 24 : 8,
              height: 8,
              margin: const EdgeInsets.symmetric(horizontal: 4),
              decoration: BoxDecoration(
                borderRadius: BorderRadius.circular(4),
                color: _currentCarouselIndex == entry.key
                    ? Color(0xFF667eea)
                    : Colors.grey.withOpacity(0.3),
              ),
            );
          }).toList(),
        ),
      ],
    );
  }

  Widget _buildCheckInSection() {
    return Container(
      margin: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        gradient: LinearGradient(
          colors: [
            Color(0xFFFFA07A).withOpacity(0.3),
            Color(0xFFFA8072).withOpacity(0.3),
          ],
        ),
        borderRadius: BorderRadius.circular(16),
        border: Border.all(
          color: Color(0xFFFFA07A).withOpacity(0.5),
          width: 1,
        ),
      ),
      child: Row(
        children: [
          Container(
            padding: const EdgeInsets.all(12),
            decoration: BoxDecoration(
              color: Colors.white,
              borderRadius: BorderRadius.circular(12),
            ),
            child: Text(
              '📅',
              style: const TextStyle(fontSize: 32),
            ),
          ),
          const SizedBox(width: 16),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                const Text(
                  '今日打卡',
                  style: TextStyle(
                    fontSize: 16,
                    fontWeight: FontWeight.bold,
                  ),
                ),
                const SizedBox(height: 4),
                Text(
                  '记录每一天的心情变化',
                  style: TextStyle(
                    fontSize: 12,
                    color: Colors.black54,
                  ),
                ),
              ],
            ),
          ),
          ElevatedButton(
            onPressed: () {
              Navigator.push(
                context,
                MaterialPageRoute(builder: (context) => const MoodDiaryPage()),
              );
            },
            style: ElevatedButton.styleFrom(
              backgroundColor: Color(0xFFFF6B9D),
              foregroundColor: Colors.white,
              shape: RoundedRectangleBorder(
                borderRadius: BorderRadius.circular(20),
              ),
              padding: const EdgeInsets.symmetric(
                horizontal: 20,
                vertical: 10,
              ),
            ),
            child: const Text('打卡'),
          ),
        ],
      ),
    );
  }

  void _onMoodSelected(String mood) {
    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(
        content: Text(_getMoodResponse(mood)),
        duration: const Duration(seconds: 2),
        behavior: SnackBarBehavior.floating,
        shape: RoundedRectangleBorder(
          borderRadius: BorderRadius.circular(10),
        ),
      ),
    );
  }

  String _getMoodResponse(String mood) {
    switch (mood) {
      case '开心':
        return '太好了！保持这份快乐吧 😊';
      case '平淡':
        return '平淡也是一种美好 ✨';
      case '低落':
        return '抱抱你，一切都会好起来的 🤗';
      case '烦躁':
        return '深呼吸，让心情平静下来 🌊';
      case '痛苦':
        return '你不是一个人，我们陪着你 💙';
      default:
        return '记录下这一刻的心情 📝';
    }
  }

  void _showComingSoonDialog(String featureName) {
    showDialog(
      context: context,
      builder: (context) => AlertDialog(
        shape: RoundedRectangleBorder(
          borderRadius: BorderRadius.circular(16),
        ),
        title: Row(
          children: [
            Text('🚧'),
            const SizedBox(width: 8),
            Text('功能开发中'),
          ],
        ),
        content: Text('$featureName 功能即将上线，敬请期待！'),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(context),
            child: const Text('知道了'),
          ),
        ],
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      body: SafeArea(
        child: SingleChildScrollView(
          child: Column(
            children: [
              const SizedBox(height: 16),
              Padding(
                padding: const EdgeInsets.symmetric(horizontal: 16),
                child: _buildMoodSelector(),
              ),
              const SizedBox(height: 16),
              _buildFeatureGrid(),
              const SizedBox(height: 8),
              _buildDailyCarousel(),
              const SizedBox(height: 16),
              _buildCheckInSection(),
              const SizedBox(height: 24),
            ],
          ),
        ),
      ),
    );
  }
}

