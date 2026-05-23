// lib/pages/relax/PsychTestPage.dart (心理测试页面)
import 'package:flutter/material.dart';

class PsychTestPage extends StatefulWidget {
  const PsychTestPage({super.key});

  @override
  State<PsychTestPage> createState() => _PsychTestPageState();
}

class _PsychTestPageState extends State<PsychTestPage> {
  final List<Map<String, dynamic>> _tests = [
    {
      'title': '压力水平测试',
      'desc': '了解你当前的压力状况',
      'icon': '📊',
      'color': Color(0xFFFF9EAA),
      'questions': 10,
      'time': '5分钟',
    },
    {
      'title': '焦虑程度评估',
      'desc': '评估你的焦虑水平',
      'icon': '😰',
      'color': Color(0xFFB693FE),
      'questions': 12,
      'time': '6分钟',
    },
    {
      'title': '抑郁情绪筛查',
      'desc': '检测抑郁倾向',
      'icon': '😔',
      'color': Color(0xFF95E1D3),
      'questions': 15,
      'time': '8分钟',
    },
    {
      'title': '睡眠质量评估',
      'desc': '了解你的睡眠状况',
      'icon': '😴',
      'color': Color(0xFFFDBF60),
      'questions': 8,
      'time': '4分钟',
    },
    {
      'title': '情绪管理能力',
      'desc': '测试情绪调节能力',
      'icon': '🎭',
      'color': Color(0xFFA8D8EA),
      'questions': 10,
      'time': '5分钟',
    },
    {
      'title': '人际关系测试',
      'desc': '评估社交能力',
      'icon': '👥',
      'color': Color(0xFFFFB6C1),
      'questions': 12,
      'time': '6分钟',
    },
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      appBar: AppBar(
        title: const Text('心理测试'),
        backgroundColor: Color(0xFFFDBF60),
        elevation: 0,
      ),
      body: SingleChildScrollView(
        child: Column(
          children: [
            // 顶部说明卡片
            Container(
              margin: const EdgeInsets.all(16),
              padding: const EdgeInsets.all(20),
              decoration: BoxDecoration(
                gradient: LinearGradient(
                  colors: [
                    Color(0xFFFDBF60).withOpacity(0.8),
                    Color(0xFFFF9EAA).withOpacity(0.8),
                  ],
                ),
                borderRadius: BorderRadius.circular(20),
                boxShadow: [
                  BoxShadow(
                    color: Color(0xFFFDBF60).withOpacity(0.3),
                    blurRadius: 10,
                    offset: const Offset(0, 4),
                  ),
                ],
              ),
              child: Column(
                children: [
                  const Text(
                    '📝',
                    style: TextStyle(fontSize: 48),
                  ),
                  const SizedBox(height: 12),
                  const Text(
                    '了解真实的自己',
                    style: TextStyle(
                      fontSize: 20,
                      fontWeight: FontWeight.bold,
                      color: Colors.white,
                    ),
                  ),
                  const SizedBox(height: 8),
                  Text(
                    '通过科学的心理测试，更好地认识自己',
                    textAlign: TextAlign.center,
                    style: TextStyle(
                      fontSize: 14,
                      color: Colors.white.withOpacity(0.9),
                    ),
                  ),
                ],
              ),
            ),
            // 测试列表
            ListView.builder(
              shrinkWrap: true,
              physics: const NeverScrollableScrollPhysics(),
              padding: const EdgeInsets.symmetric(horizontal: 16),
              itemCount: _tests.length,
              itemBuilder: (context, index) {
                return _buildTestCard(_tests[index]);
              },
            ),
            const SizedBox(height: 20),
          ],
        ),
      ),
    );
  }

  Widget _buildTestCard(Map<String, dynamic> test) {
    return Container(
      margin: const EdgeInsets.only(bottom: 16),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(16),
        boxShadow: [
          BoxShadow(
            color: Colors.black.withOpacity(0.05),
            blurRadius: 10,
            offset: const Offset(0, 2),
          ),
        ],
      ),
      child: Material(
        color: Colors.transparent,
        child: InkWell(
          onTap: () {
            _startTest(test);
          },
          borderRadius: BorderRadius.circular(16),
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: Row(
              children: [
                // 图标
                Container(
                  width: 60,
                  height: 60,
                  decoration: BoxDecoration(
                    color: test['color'].withOpacity(0.2),
                    borderRadius: BorderRadius.circular(12),
                  ),
                  child: Center(
                    child: Text(
                      test['icon'],
                      style: const TextStyle(fontSize: 32),
                    ),
                  ),
                ),
                const SizedBox(width: 16),
                // 信息
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(
                        test['title'],
                        style: const TextStyle(
                          fontSize: 16,
                          fontWeight: FontWeight.bold,
                        ),
                      ),
                      const SizedBox(height: 4),
                      Text(
                        test['desc'],
                        style: TextStyle(
                          fontSize: 13,
                          color: Colors.grey[600],
                        ),
                      ),
                      const SizedBox(height: 8),
                      Row(
                        children: [
                          _buildTag('${test['questions']}题', Icons.quiz),
                          const SizedBox(width: 12),
                          _buildTag(test['time'], Icons.access_time),
                        ],
                      ),
                    ],
                  ),
                ),
                // 箭头
                Icon(
                  Icons.arrow_forward_ios,
                  size: 16,
                  color: Colors.grey[400],
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }

  Widget _buildTag(String text, IconData icon) {
    return Container(
      padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 4),
      decoration: BoxDecoration(
        color: Colors.grey[100],
        borderRadius: BorderRadius.circular(12),
      ),
      child: Row(
        mainAxisSize: MainAxisSize.min,
        children: [
          Icon(icon, size: 12, color: Colors.grey[600]),
          const SizedBox(width: 4),
          Text(
            text,
            style: TextStyle(
              fontSize: 11,
              color: Colors.grey[600],
            ),
          ),
        ],
      ),
    );
  }

  void _startTest(Map<String, dynamic> test) {
    Navigator.push(
      context,
      MaterialPageRoute(
        builder: (context) => TestQuestionsPage(test: test),
      ),
    );
  }
}

// 测试问题页面
class TestQuestionsPage extends StatefulWidget {
  final Map<String, dynamic> test;

  const TestQuestionsPage({super.key, required this.test});

  @override
  State<TestQuestionsPage> createState() => _TestQuestionsPageState();
}

class _TestQuestionsPageState extends State<TestQuestionsPage> {
  int _currentQuestion = 0;
  final List<int> _answers = [];

  final List<Map<String, dynamic>> _questions = [
    {
      'question': '最近一周，你是否经常感到疲惫？',
      'options': ['从不', '偶尔', '经常', '总是'],
    },
    {
      'question': '你是否难以集中注意力？',
      'options': ['从不', '偶尔', '经常', '总是'],
    },
    {
      'question': '你是否感到焦虑或担心？',
      'options': ['从不', '偶尔', '经常', '总是'],
    },
    {
      'question': '你的睡眠质量如何？',
      'options': ['很好', '一般', '较差', '很差'],
    },
    {
      'question': '你是否容易感到情绪低落？',
      'options': ['从不', '偶尔', '经常', '总是'],
    },
  ];

  @override
  Widget build(BuildContext context) {
    final progress = (_currentQuestion + 1) / _questions.length;

    return Scaffold(
      backgroundColor: Color(0xFFF5F5F5),
      appBar: AppBar(
        title: Text(widget.test['title']),
        backgroundColor: widget.test['color'],
        elevation: 0,
      ),
      body: Column(
        children: [
          // 进度条
          Container(
            padding: const EdgeInsets.all(16),
            color: Colors.white,
            child: Column(
              children: [
                Row(
                  mainAxisAlignment: MainAxisAlignment.spaceBetween,
                  children: [
                    Text(
                      '问题 ${_currentQuestion + 1}/${_questions.length}',
                      style: const TextStyle(
                        fontSize: 14,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                    Text(
                      '${(progress * 100).toInt()}%',
                      style: TextStyle(
                        fontSize: 14,
                        color: widget.test['color'],
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                  ],
                ),
                const SizedBox(height: 8),
                LinearProgressIndicator(
                  value: progress,
                  backgroundColor: Colors.grey[200],
                  valueColor: AlwaysStoppedAnimation<Color>(
                    widget.test['color'],
                  ),
                  minHeight: 8,
                  borderRadius: BorderRadius.circular(4),
                ),
              ],
            ),
          ),
          // 问题内容
          Expanded(
            child: SingleChildScrollView(
              padding: const EdgeInsets.all(20),
              child: Column(
                children: [
                  Container(
                    padding: const EdgeInsets.all(24),
                    decoration: BoxDecoration(
                      color: Colors.white,
                      borderRadius: BorderRadius.circular(20),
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
                          widget.test['icon'],
                          style: const TextStyle(fontSize: 48),
                        ),
                        const SizedBox(height: 16),
                        Text(
                          _questions[_currentQuestion]['question'],
                          textAlign: TextAlign.center,
                          style: const TextStyle(
                            fontSize: 18,
                            fontWeight: FontWeight.bold,
                            height: 1.5,
                          ),
                        ),
                      ],
                    ),
                  ),
                  const SizedBox(height: 24),
                  // 选项
                  ...List.generate(
                    _questions[_currentQuestion]['options'].length,
                    (index) => _buildOptionButton(
                      _questions[_currentQuestion]['options'][index],
                      index,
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

  Widget _buildOptionButton(String option, int value) {
    return Container(
      margin: const EdgeInsets.only(bottom: 12),
      child: Material(
        color: Colors.white,
        borderRadius: BorderRadius.circular(16),
        child: InkWell(
          onTap: () => _selectAnswer(value),
          borderRadius: BorderRadius.circular(16),
          child: Container(
            padding: const EdgeInsets.all(20),
            decoration: BoxDecoration(
              borderRadius: BorderRadius.circular(16),
              border: Border.all(
                color: Colors.grey[300]!,
                width: 1,
              ),
            ),
            child: Row(
              children: [
                Container(
                  width: 32,
                  height: 32,
                  decoration: BoxDecoration(
                    shape: BoxShape.circle,
                    border: Border.all(
                      color: widget.test['color'],
                      width: 2,
                    ),
                  ),
                  child: Center(
                    child: Text(
                      String.fromCharCode(65 + value),
                      style: TextStyle(
                        color: widget.test['color'],
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                  ),
                ),
                const SizedBox(width: 16),
                Expanded(
                  child: Text(
                    option,
                    style: const TextStyle(
                      fontSize: 16,
                    ),
                  ),
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }

  void _selectAnswer(int value) {
    setState(() {
      if (_answers.length > _currentQuestion) {
        _answers[_currentQuestion] = value;
      } else {
        _answers.add(value);
      }

      if (_currentQuestion < _questions.length - 1) {
        _currentQuestion++;
      } else {
        _showResult();
      }
    });
  }

  void _showResult() {
    final totalScore = _answers.reduce((a, b) => a + b);
    final maxScore = _questions.length * 3;
    final percentage = (totalScore / maxScore * 100).toInt();

    String result;
    String advice;
    String emoji;

    if (percentage < 30) {
      result = '状态良好';
      advice = '继续保持积极的生活态度！';
      emoji = '😊';
    } else if (percentage < 60) {
      result = '轻度压力';
      advice = '注意调节，适当放松。';
      emoji = '😐';
    } else {
      result = '需要关注';
      advice = '建议寻求专业帮助。';
      emoji = '😔';
    }

    showDialog(
      context: context,
      barrierDismissible: false,
      builder: (context) => AlertDialog(
        shape: RoundedRectangleBorder(
          borderRadius: BorderRadius.circular(20),
        ),
        content: Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            Text(
              emoji,
              style: const TextStyle(fontSize: 64),
            ),
            const SizedBox(height: 16),
            Text(
              '测试完成',
              style: TextStyle(
                fontSize: 24,
                fontWeight: FontWeight.bold,
                color: widget.test['color'],
              ),
            ),
            const SizedBox(height: 16),
            Text(
              result,
              style: const TextStyle(
                fontSize: 20,
                fontWeight: FontWeight.bold,
              ),
            ),
            const SizedBox(height: 8),
            Text(
              advice,
              textAlign: TextAlign.center,
              style: TextStyle(
                fontSize: 14,
                color: Colors.grey[600],
              ),
            ),
            const SizedBox(height: 20),
            Container(
              padding: const EdgeInsets.all(16),
              decoration: BoxDecoration(
                color: widget.test['color'].withOpacity(0.1),
                borderRadius: BorderRadius.circular(12),
              ),
              child: Column(
                children: [
                  Text(
                    '得分',
                    style: TextStyle(
                      fontSize: 12,
                      color: Colors.grey[600],
                    ),
                  ),
                  const SizedBox(height: 4),
                  Text(
                    '$percentage/100',
                    style: TextStyle(
                      fontSize: 32,
                      fontWeight: FontWeight.bold,
                      color: widget.test['color'],
                    ),
                  ),
                ],
              ),
            ),
          ],
        ),
        actions: [
          TextButton(
            onPressed: () {
              Navigator.pop(context);
              Navigator.pop(context);
            },
            child: const Text('完成'),
          ),
        ],
      ),
    );
  }
}

