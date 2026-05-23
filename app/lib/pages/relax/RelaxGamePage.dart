// lib/pages/relax/RelaxGamePage.dart (解压游戏页面)
import 'package:flutter/material.dart';
import 'dart:math';

class RelaxGamePage extends StatefulWidget {
  const RelaxGamePage({super.key});

  @override
  State<RelaxGamePage> createState() => _RelaxGamePageState();
}

class _RelaxGamePageState extends State<RelaxGamePage> {
  final List<Map<String, dynamic>> _games = [
    {
      'title': '泡泡纸',
      'desc': '捏爆所有泡泡',
      'icon': '🫧',
      'color': Color(0xFFFF9EAA),
      'page': BubbleWrapGame(),
    },
    {
      'title': '电子木鱼',
      'desc': '功德+1',
      'icon': '🪵',
      'color': Color(0xFFD4A5A5),
      'page': WoodenFishGame(),
    },
    {
      'title': '打地鼠',
      'desc': '考验反应速度',
      'icon': '🔨',
      'color': Color(0xFFA8D8EA),
      'page': WhackAMoleGame(),
    },
    {
      'title': '涂鸦板',
      'desc': '自由绘画',
      'icon': '🎨',
      'color': Color(0xFFB693FE),
      'page': null,
    },
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      appBar: AppBar(
        title: const Text('解压游戏'),
        backgroundColor: Color(0xFFA8D8EA),
        elevation: 0,
      ),
      body: GridView.builder(
        padding: const EdgeInsets.all(16),
        gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
          crossAxisCount: 2,
          crossAxisSpacing: 16,
          mainAxisSpacing: 16,
          childAspectRatio: 1.1,
        ),
        itemCount: _games.length,
        itemBuilder: (context, index) {
          final game = _games[index];
          return GestureDetector(
            onTap: () {
              if (game['page'] != null) {
                Navigator.push(
                  context,
                  MaterialPageRoute(builder: (context) => game['page']),
                );
              } else {
                _showComingSoon(game['title']);
              }
            },
            child: Container(
              decoration: BoxDecoration(
                gradient: LinearGradient(
                  begin: Alignment.topLeft,
                  end: Alignment.bottomRight,
                  colors: [
                    game['color'].withOpacity(0.8),
                    game['color'].withOpacity(0.6),
                  ],
                ),
                borderRadius: BorderRadius.circular(20),
                boxShadow: [
                  BoxShadow(
                    color: game['color'].withOpacity(0.3),
                    blurRadius: 10,
                    offset: const Offset(0, 4),
                  ),
                ],
              ),
              child: Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  Text(
                    game['icon'],
                    style: const TextStyle(fontSize: 56),
                  ),
                  const SizedBox(height: 12),
                  Text(
                    game['title'],
                    style: const TextStyle(
                      fontSize: 18,
                      fontWeight: FontWeight.bold,
                      color: Colors.white,
                    ),
                  ),
                  const SizedBox(height: 4),
                  Text(
                    game['desc'],
                    style: TextStyle(
                      fontSize: 12,
                      color: Colors.white.withOpacity(0.8),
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

  void _showComingSoon(String gameName) {
    showDialog(
      context: context,
      builder: (context) => AlertDialog(
        shape: RoundedRectangleBorder(
          borderRadius: BorderRadius.circular(16),
        ),
        title: const Text('🚧 开发中'),
        content: Text('$gameName 即将上线！'),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(context),
            child: const Text('知道了'),
          ),
        ],
      ),
    );
  }
}

// 泡泡纸游戏
class BubbleWrapGame extends StatefulWidget {
  const BubbleWrapGame({super.key});

  @override
  State<BubbleWrapGame> createState() => _BubbleWrapGameState();
}

class _BubbleWrapGameState extends State<BubbleWrapGame> {
  final List<bool> _popped = List.generate(80, (index) => false);
  int _poppedCount = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      appBar: AppBar(
        title: const Text('泡泡纸'),
        backgroundColor: Color(0xFFFF9EAA),
        elevation: 0,
        actions: [
          Center(
            child: Padding(
              padding: const EdgeInsets.only(right: 16),
              child: Text(
                '已捏爆: $_poppedCount',
                style: const TextStyle(
                  fontSize: 16,
                  fontWeight: FontWeight.bold,
                ),
              ),
            ),
          ),
        ],
      ),
      body: GridView.builder(
        padding: const EdgeInsets.all(16),
        gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
          crossAxisCount: 8,
          crossAxisSpacing: 8,
          mainAxisSpacing: 8,
        ),
        itemCount: _popped.length,
        itemBuilder: (context, index) {
          return GestureDetector(
            onTap: () {
              if (!_popped[index]) {
                setState(() {
                  _popped[index] = true;
                  _poppedCount++;
                });
              }
            },
            child: AnimatedContainer(
              duration: const Duration(milliseconds: 200),
              decoration: BoxDecoration(
                color: _popped[index]
                    ? Colors.grey[300]
                    : Color(0xFFFF9EAA).withOpacity(0.7),
                shape: BoxShape.circle,
                boxShadow: _popped[index]
                    ? []
                    : [
                        BoxShadow(
                          color: Color(0xFFFF9EAA).withOpacity(0.5),
                          blurRadius: 4,
                          offset: const Offset(0, 2),
                        ),
                      ],
              ),
              child: _popped[index]
                  ? const Icon(Icons.check, color: Colors.white, size: 16)
                  : null,
            ),
          );
        },
      ),
      floatingActionButton: FloatingActionButton.extended(
        onPressed: () {
          setState(() {
            _popped.fillRange(0, _popped.length, false);
            _poppedCount = 0;
          });
        },
        backgroundColor: Color(0xFFFF9EAA),
        icon: const Icon(Icons.refresh),
        label: const Text('重置'),
      ),
    );
  }
}

// 电子木鱼游戏
class WoodenFishGame extends StatefulWidget {
  const WoodenFishGame({super.key});

  @override
  State<WoodenFishGame> createState() => _WoodenFishGameState();
}

class _WoodenFishGameState extends State<WoodenFishGame>
    with SingleTickerProviderStateMixin {
  int _merit = 0;
  late AnimationController _controller;
  late Animation<double> _animation;

  @override
  void initState() {
    super.initState();
    _controller = AnimationController(
      vsync: this,
      duration: const Duration(milliseconds: 300),
    );
    _animation = Tween<double>(begin: 1.0, end: 0.9).animate(
      CurvedAnimation(parent: _controller, curve: Curves.easeInOut),
    );
  }

  @override
  void dispose() {
    _controller.dispose();
    super.dispose();
  }

  void _tap() {
    setState(() {
      _merit++;
    });
    _controller.forward().then((_) => _controller.reverse());
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFFFF8E7),
      appBar: AppBar(
        title: const Text('电子木鱼'),
        backgroundColor: Color(0xFFD4A5A5),
        elevation: 0,
      ),
      body: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: [
          const Text(
            '功德',
            style: TextStyle(
              fontSize: 24,
              color: Colors.brown,
            ),
          ),
          const SizedBox(height: 8),
          Text(
            '$_merit',
            style: TextStyle(
              fontSize: 64,
              fontWeight: FontWeight.bold,
              color: Color(0xFFD4A5A5),
            ),
          ),
          const SizedBox(height: 40),
          GestureDetector(
            onTap: _tap,
            child: ScaleTransition(
              scale: _animation,
              child: Container(
                width: 200,
                height: 200,
                decoration: BoxDecoration(
                  shape: BoxShape.circle,
                  gradient: RadialGradient(
                    colors: [
                      Color(0xFFD4A5A5),
                      Color(0xFF8B6F6F),
                    ],
                  ),
                  boxShadow: [
                    BoxShadow(
                      color: Color(0xFFD4A5A5).withOpacity(0.5),
                      blurRadius: 20,
                      offset: const Offset(0, 10),
                    ),
                  ],
                ),
                child: const Center(
                  child: Text(
                    '🪵',
                    style: TextStyle(fontSize: 80),
                  ),
                ),
              ),
            ),
          ),
          const SizedBox(height: 40),
          const Text(
            '点击木鱼，积累功德',
            style: TextStyle(
              fontSize: 16,
              color: Colors.brown,
            ),
          ),
        ],
      ),
    );
  }
}

// 打地鼠游戏
class WhackAMoleGame extends StatefulWidget {
  const WhackAMoleGame({super.key});

  @override
  State<WhackAMoleGame> createState() => _WhackAMoleGameState();
}

class _WhackAMoleGameState extends State<WhackAMoleGame> {
  int _score = 0;
  int _timeLeft = 30;
  bool _isPlaying = false;
  List<bool> _moles = List.generate(9, (index) => false);
  int _currentMole = -1;

  void _startGame() {
    setState(() {
      _isPlaying = true;
      _score = 0;
      _timeLeft = 30;
    });
    _countdown();
    _showMole();
  }

  void _countdown() {
    Future.delayed(const Duration(seconds: 1), () {
      if (_isPlaying && _timeLeft > 0) {
        setState(() {
          _timeLeft--;
        });
        _countdown();
      } else if (_timeLeft == 0) {
        _endGame();
      }
    });
  }

  void _showMole() {
    if (!_isPlaying) return;

    final random = Random();
    setState(() {
      _moles = List.generate(9, (index) => false);
      _currentMole = random.nextInt(9);
      _moles[_currentMole] = true;
    });

    Future.delayed(const Duration(milliseconds: 800), () {
      if (_isPlaying) {
        _showMole();
      }
    });
  }

  void _whack(int index) {
    if (_moles[index] && _isPlaying) {
      setState(() {
        _score++;
        _moles[index] = false;
      });
    }
  }

  void _endGame() {
    setState(() {
      _isPlaying = false;
    });
    showDialog(
      context: context,
      builder: (context) => AlertDialog(
        shape: RoundedRectangleBorder(
          borderRadius: BorderRadius.circular(16),
        ),
        title: const Text('游戏结束'),
        content: Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            const Text(
              '🎉',
              style: TextStyle(fontSize: 48),
            ),
            const SizedBox(height: 16),
            Text(
              '你的得分：$_score',
              style: const TextStyle(
                fontSize: 24,
                fontWeight: FontWeight.bold,
              ),
            ),
          ],
        ),
        actions: [
          TextButton(
            onPressed: () {
              Navigator.pop(context);
              _startGame();
            },
            child: const Text('再玩一次'),
          ),
          TextButton(
            onPressed: () => Navigator.pop(context),
            child: const Text('返回'),
          ),
        ],
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      appBar: AppBar(
        title: const Text('打地鼠'),
        backgroundColor: Color(0xFFA8D8EA),
        elevation: 0,
      ),
      body: Column(
        children: [
          // 分数和时间
          Container(
            padding: const EdgeInsets.all(20),
            color: Colors.white,
            child: Row(
              mainAxisAlignment: MainAxisAlignment.spaceAround,
              children: [
                Column(
                  children: [
                    const Text(
                      '得分',
                      style: TextStyle(fontSize: 16),
                    ),
                    const SizedBox(height: 4),
                    Text(
                      '$_score',
                      style: TextStyle(
                        fontSize: 32,
                        fontWeight: FontWeight.bold,
                        color: Color(0xFFA8D8EA),
                      ),
                    ),
                  ],
                ),
                Column(
                  children: [
                    const Text(
                      '剩余时间',
                      style: TextStyle(fontSize: 16),
                    ),
                    const SizedBox(height: 4),
                    Text(
                      '$_timeLeft秒',
                      style: TextStyle(
                        fontSize: 32,
                        fontWeight: FontWeight.bold,
                        color: _timeLeft < 10 ? Colors.red : Color(0xFFA8D8EA),
                      ),
                    ),
                  ],
                ),
              ],
            ),
          ),
          // 游戏区域
          Expanded(
            child: Center(
              child: _isPlaying
                  ? GridView.builder(
                      shrinkWrap: true,
                      padding: const EdgeInsets.all(20),
                      gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
                        crossAxisCount: 3,
                        crossAxisSpacing: 16,
                        mainAxisSpacing: 16,
                      ),
                      itemCount: 9,
                      itemBuilder: (context, index) {
                        return GestureDetector(
                          onTap: () => _whack(index),
                          child: Container(
                            decoration: BoxDecoration(
                              color: Colors.brown[200],
                              borderRadius: BorderRadius.circular(16),
                              border: Border.all(
                                color: Colors.brown[400]!,
                                width: 3,
                              ),
                            ),
                            child: Center(
                              child: AnimatedSwitcher(
                                duration: const Duration(milliseconds: 200),
                                child: _moles[index]
                                    ? const Text(
                                        '🐹',
                                        key: ValueKey('mole'),
                                        style: TextStyle(fontSize: 48),
                                      )
                                    : const SizedBox.shrink(
                                        key: ValueKey('empty'),
                                      ),
                              ),
                            ),
                          ),
                        );
                      },
                    )
                  : Column(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        const Text(
                          '🔨',
                          style: TextStyle(fontSize: 80),
                        ),
                        const SizedBox(height: 20),
                        ElevatedButton(
                          onPressed: _startGame,
                          style: ElevatedButton.styleFrom(
                            backgroundColor: Color(0xFFA8D8EA),
                            padding: const EdgeInsets.symmetric(
                              horizontal: 40,
                              vertical: 16,
                            ),
                            shape: RoundedRectangleBorder(
                              borderRadius: BorderRadius.circular(20),
                            ),
                          ),
                          child: const Text(
                            '开始游戏',
                            style: TextStyle(
                              fontSize: 20,
                              fontWeight: FontWeight.bold,
                            ),
                          ),
                        ),
                      ],
                    ),
            ),
          ),
        ],
      ),
    );
  }
}

