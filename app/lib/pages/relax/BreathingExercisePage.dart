// lib/pages/relax/BreathingExercisePage.dart (呼吸冥想页面)
import 'package:flutter/material.dart';
import 'dart:math';

class BreathingExercisePage extends StatefulWidget {
  const BreathingExercisePage({super.key});

  @override
  State<BreathingExercisePage> createState() => _BreathingExercisePageState();
}

class _BreathingExercisePageState extends State<BreathingExercisePage>
    with TickerProviderStateMixin {
  late AnimationController _breathController;
  late AnimationController _rotationController;
  late Animation<double> _breathAnimation;
  
  bool _isBreathing = false;
  int _cycleCount = 0;
  String _currentPhase = '准备开始';
  Color _currentColor = Color(0xFF95E1D3);

  final List<Map<String, dynamic>> _breathPatterns = [
    {
      'name': '基础呼吸',
      'inhale': 4,
      'hold': 4,
      'exhale': 4,
      'icon': '🌊',
      'color': Color(0xFF95E1D3),
    },
    {
      'name': '深度放松',
      'inhale': 4,
      'hold': 7,
      'exhale': 8,
      'icon': '🌙',
      'color': Color(0xFFB693FE),
    },
    {
      'name': '快速平静',
      'inhale': 3,
      'hold': 3,
      'exhale': 3,
      'icon': '⚡',
      'color': Color(0xFFFF9EAA),
    },
    {
      'name': '能量提升',
      'inhale': 5,
      'hold': 5,
      'exhale': 5,
      'icon': '☀️',
      'color': Color(0xFFFDBF60),
    },
  ];

  int _selectedPattern = 0;

  @override
  void initState() {
    super.initState();
    
    _breathController = AnimationController(
      vsync: this,
      duration: const Duration(seconds: 12),
    );

    _rotationController = AnimationController(
      vsync: this,
      duration: const Duration(seconds: 20),
    )..repeat();

    _breathAnimation = Tween<double>(begin: 0.5, end: 1.0).animate(
      CurvedAnimation(
        parent: _breathController,
        curve: Curves.easeInOut,
      ),
    );

    _breathController.addListener(() {
      final progress = _breathController.value;
      setState(() {
        if (progress < 0.33) {
          _currentPhase = '吸气...';
          _currentColor = Color(0xFF95E1D3);
        } else if (progress < 0.66) {
          _currentPhase = '屏住...';
          _currentColor = Color(0xFFFDBF60);
        } else {
          _currentPhase = '呼气...';
          _currentColor = Color(0xFFB693FE);
        }
      });
    });

    _breathController.addStatusListener((status) {
      if (status == AnimationStatus.completed && _isBreathing) {
        setState(() {
          _cycleCount++;
        });
        _breathController.forward(from: 0);
      }
    });
  }

  @override
  void dispose() {
    _breathController.dispose();
    _rotationController.dispose();
    super.dispose();
  }

  void _toggleBreathing() {
    setState(() {
      _isBreathing = !_isBreathing;
      if (_isBreathing) {
        _cycleCount = 0;
        _breathController.forward(from: 0);
      } else {
        _breathController.stop();
        _currentPhase = '已暂停';
      }
    });
  }

  void _resetBreathing() {
    setState(() {
      _isBreathing = false;
      _cycleCount = 0;
      _currentPhase = '准备开始';
      _breathController.reset();
    });
  }

  Widget _buildBreathingCircle() {
    return AnimatedBuilder(
      animation: Listenable.merge([_breathAnimation, _rotationController]),
      builder: (context, child) {
        return Stack(
          alignment: Alignment.center,
          children: [
            // 外层旋转光环
            Transform.rotate(
              angle: _rotationController.value * 2 * pi,
              child: Container(
                width: 300 * _breathAnimation.value,
                height: 300 * _breathAnimation.value,
                decoration: BoxDecoration(
                  shape: BoxShape.circle,
                  gradient: RadialGradient(
                    colors: [
                      _currentColor.withOpacity(0.0),
                      _currentColor.withOpacity(0.1),
                      _currentColor.withOpacity(0.2),
                    ],
                  ),
                ),
              ),
            ),
            // 中层呼吸圆
            Container(
              width: 200 * _breathAnimation.value,
              height: 200 * _breathAnimation.value,
              decoration: BoxDecoration(
                shape: BoxShape.circle,
                gradient: RadialGradient(
                  colors: [
                    _currentColor.withOpacity(0.6),
                    _currentColor.withOpacity(0.3),
                  ],
                ),
                boxShadow: [
                  BoxShadow(
                    color: _currentColor.withOpacity(0.5),
                    blurRadius: 30 * _breathAnimation.value,
                    spreadRadius: 10 * _breathAnimation.value,
                  ),
                ],
              ),
            ),
            // 内层核心圆
            Container(
              width: 120 * _breathAnimation.value,
              height: 120 * _breathAnimation.value,
              decoration: BoxDecoration(
                shape: BoxShape.circle,
                color: Colors.white,
                boxShadow: [
                  BoxShadow(
                    color: _currentColor.withOpacity(0.3),
                    blurRadius: 20,
                    spreadRadius: 5,
                  ),
                ],
              ),
              child: Center(
                child: Text(
                  _breathPatterns[_selectedPattern]['icon'],
                  style: TextStyle(
                    fontSize: 50 * _breathAnimation.value,
                  ),
                ),
              ),
            ),
          ],
        );
      },
    );
  }

  Widget _buildPatternSelector() {
    return Container(
      height: 100,
      child: ListView.builder(
        scrollDirection: Axis.horizontal,
        padding: const EdgeInsets.symmetric(horizontal: 16),
        itemCount: _breathPatterns.length,
        itemBuilder: (context, index) {
          final pattern = _breathPatterns[index];
          final isSelected = _selectedPattern == index;
          
          return GestureDetector(
            onTap: () {
              if (!_isBreathing) {
                setState(() {
                  _selectedPattern = index;
                  _currentColor = pattern['color'];
                });
              }
            },
            child: AnimatedContainer(
              duration: const Duration(milliseconds: 300),
              width: 80,
              margin: const EdgeInsets.symmetric(horizontal: 8),
              decoration: BoxDecoration(
                color: isSelected
                    ? pattern['color']
                    : pattern['color'].withOpacity(0.3),
                borderRadius: BorderRadius.circular(16),
                border: Border.all(
                  color: isSelected
                      ? pattern['color']
                      : Colors.transparent,
                  width: 2,
                ),
                boxShadow: isSelected
                    ? [
                        BoxShadow(
                          color: pattern['color'].withOpacity(0.5),
                          blurRadius: 10,
                          offset: const Offset(0, 4),
                        ),
                      ]
                    : [],
              ),
              child: Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  Text(
                    pattern['icon'],
                    style: const TextStyle(fontSize: 32),
                  ),
                  const SizedBox(height: 4),
                  Text(
                    pattern['name'],
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      fontSize: 10,
                      color: isSelected ? Colors.white : Colors.black87,
                      fontWeight:
                          isSelected ? FontWeight.bold : FontWeight.normal,
                    ),
                  ),
                ],
              ),
            ),
          );
        },
      ),
    );
  }

  Widget _buildControls() {
    return Container(
      padding: const EdgeInsets.all(24),
      child: Column(
        children: [
          // 当前状态
          Container(
            padding: const EdgeInsets.symmetric(vertical: 12, horizontal: 24),
            decoration: BoxDecoration(
              color: _currentColor.withOpacity(0.2),
              borderRadius: BorderRadius.circular(20),
            ),
            child: Text(
              _currentPhase,
              style: TextStyle(
                fontSize: 24,
                fontWeight: FontWeight.bold,
                color: _currentColor,
              ),
            ),
          ),
          const SizedBox(height: 16),
          // 循环计数
          Text(
            '已完成 $_cycleCount 个循环',
            style: TextStyle(
              fontSize: 16,
              color: Colors.grey[600],
            ),
          ),
          const SizedBox(height: 24),
          // 控制按钮
          Row(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              // 开始/暂停按钮
              ElevatedButton(
                onPressed: _toggleBreathing,
                style: ElevatedButton.styleFrom(
                  backgroundColor: _currentColor,
                  foregroundColor: Colors.white,
                  shape: const CircleBorder(),
                  padding: const EdgeInsets.all(24),
                  elevation: 8,
                ),
                child: Icon(
                  _isBreathing ? Icons.pause : Icons.play_arrow,
                  size: 40,
                ),
              ),
              const SizedBox(width: 24),
              // 重置按钮
              ElevatedButton(
                onPressed: _resetBreathing,
                style: ElevatedButton.styleFrom(
                  backgroundColor: Colors.grey[300],
                  foregroundColor: Colors.black87,
                  shape: const CircleBorder(),
                  padding: const EdgeInsets.all(20),
                  elevation: 4,
                ),
                child: const Icon(
                  Icons.refresh,
                  size: 32,
                ),
              ),
            ],
          ),
        ],
      ),
    );
  }

  Widget _buildInfoCard() {
    final pattern = _breathPatterns[_selectedPattern];
    return Container(
      margin: const EdgeInsets.all(16),
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(16),
        boxShadow: [
          BoxShadow(
            color: Colors.black.withOpacity(0.05),
            blurRadius: 10,
            offset: const Offset(0, 4),
          ),
        ],
      ),
      child: Column(
        children: [
          Text(
            '${pattern['name']} 模式',
            style: const TextStyle(
              fontSize: 18,
              fontWeight: FontWeight.bold,
            ),
          ),
          const SizedBox(height: 12),
          Row(
            mainAxisAlignment: MainAxisAlignment.spaceAround,
            children: [
              _buildInfoItem('吸气', '${pattern['inhale']}秒', Icons.arrow_downward),
              _buildInfoItem('屏住', '${pattern['hold']}秒', Icons.pause),
              _buildInfoItem('呼气', '${pattern['exhale']}秒', Icons.arrow_upward),
            ],
          ),
        ],
      ),
    );
  }

  Widget _buildInfoItem(String label, String value, IconData icon) {
    return Column(
      children: [
        Icon(icon, color: _currentColor, size: 24),
        const SizedBox(height: 4),
        Text(
          label,
          style: TextStyle(
            fontSize: 12,
            color: Colors.grey[600],
          ),
        ),
        const SizedBox(height: 2),
        Text(
          value,
          style: const TextStyle(
            fontSize: 16,
            fontWeight: FontWeight.bold,
          ),
        ),
      ],
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      appBar: AppBar(
        title: const Text('呼吸冥想'),
        backgroundColor: _currentColor,
        elevation: 0,
      ),
      body: SingleChildScrollView(
        child: Column(
          children: [
            const SizedBox(height: 40),
            // 呼吸动画圆
            SizedBox(
              height: 350,
              child: Center(
                child: _buildBreathingCircle(),
              ),
            ),
            const SizedBox(height: 20),
            // 控制按钮
            _buildControls(),
            const SizedBox(height: 20),
            // 模式选择器
            const Padding(
              padding: EdgeInsets.symmetric(horizontal: 16),
              child: Align(
                alignment: Alignment.centerLeft,
                child: Text(
                  '选择呼吸模式',
                  style: TextStyle(
                    fontSize: 16,
                    fontWeight: FontWeight.bold,
                  ),
                ),
              ),
            ),
            const SizedBox(height: 12),
            _buildPatternSelector(),
            const SizedBox(height: 20),
            // 信息卡片
            _buildInfoCard(),
            const SizedBox(height: 20),
          ],
        ),
      ),
    );
  }
}

