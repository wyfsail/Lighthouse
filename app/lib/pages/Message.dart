// lib/pages/Message.dart (消息页面)
import 'package:flutter/material.dart';
import '../services/APIService.dart';
import 'package:intl/intl.dart';

class MessagePage extends StatefulWidget {
  const MessagePage({super.key});

  @override
  State<MessagePage> createState() => _MessagePageState();
}

class _MessagePageState extends State<MessagePage> {
  List<dynamic> _announcements = [];
  List<dynamic> _messages = [];
  bool _isLoading = true;
  String _errorMessage = '';

  @override
  void initState() {
    super.initState();
    _fetchData();
  }

  // 获取数据
  Future<void> _fetchData() async {
    setState(() {
      _isLoading = true;
      _errorMessage = '';
    });

    try {
      // 并行获取通知公告和消息列表
      final results = await Future.wait([
        ApiService.getLatestAnnouncements(limit: 10),
        ApiService.getMyMessageList(),
      ]);

      setState(() {
        // 处理通知公告
        if (results[0]['code'] == 200 && results[0]['data'] != null) {
          _announcements = results[0]['data'] as List<dynamic>;
        }

        // 处理消息列表
        if (results[1]['code'] == 200 && results[1]['data'] != null) {
          _messages = results[1]['data'] as List<dynamic>;
        }

        _isLoading = false;
      });
    } catch (e) {
      setState(() {
        _errorMessage = '获取数据失败: $e';
        _isLoading = false;
      });
    }
  }

  // 格式化时间
  String _formatTime(String? dateTimeStr) {
    if (dateTimeStr == null) return '';
    try {
      final dateTime = DateTime.parse(dateTimeStr);
      final now = DateTime.now();
      final difference = now.difference(dateTime);

      if (difference.inDays == 0) {
        return DateFormat('HH:mm').format(dateTime);
      } else if (difference.inDays == 1) {
        return '昨天';
      } else if (difference.inDays < 7) {
        return '${difference.inDays}天前';
      } else {
        return DateFormat('MM-dd').format(dateTime);
      }
    } catch (e) {
      return '';
    }
  }

  // 构建通知公告项
  Widget _buildAnnouncementItem(Map<String, dynamic> item) {
    final type = item['type'] ?? 'NOTICE';
    final title = item['title'] ?? '系统通知';
    final content = item['content'] ?? '';
    final createTime = item['createTime'];

    return ListTile(
      leading: CircleAvatar(
        backgroundColor: Colors.blue[100],
        child: Icon(
          type == 'ANNOUNCEMENT' ? Icons.campaign : Icons.notifications,
          color: Colors.blue[700],
        ),
      ),
      title: Text(
        type == 'ANNOUNCEMENT' ? '系统公告' : '系统通知',
        style: const TextStyle(fontWeight: FontWeight.w500),
      ),
      subtitle: Text(
        '$title: $content',
        maxLines: 2,
        overflow: TextOverflow.ellipsis,
      ),
      trailing: Text(
        _formatTime(createTime),
        style: TextStyle(color: Colors.grey[500], fontSize: 12),
      ),
      onTap: () {
        // 显示详情对话框
        _showAnnouncementDetail(item);
      },
    );
  }

  // 构建用户消息项
  Widget _buildMessageItem(Map<String, dynamic> item) {
    final title = item['title'] ?? '系统消息';
    final content = item['content'] ?? '';
    final createTime = item['createTime'];
    final isRead = item['isRead'] ?? false;

    return ListTile(
      leading: CircleAvatar(
        backgroundColor: Colors.grey[200],
        child: Icon(
          Icons.mail,
          color: isRead ? Colors.grey[500] : Colors.blue[700],
        ),
      ),
      title: Row(
        children: [
          Expanded(
            child: Text(
              title,
              style: TextStyle(
                fontWeight: isRead ? FontWeight.normal : FontWeight.w500,
              ),
            ),
          ),
          if (!isRead)
            Container(
              padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
              decoration: BoxDecoration(
                color: Colors.red,
                borderRadius: BorderRadius.circular(10),
              ),
              child: const Text(
                '未读',
                style: TextStyle(color: Colors.white, fontSize: 10),
              ),
            ),
        ],
      ),
      subtitle: Text(
        content,
        maxLines: 2,
        overflow: TextOverflow.ellipsis,
      ),
      trailing: Text(
        _formatTime(createTime),
        style: TextStyle(color: Colors.grey[500], fontSize: 12),
      ),
      onTap: () {
        // 显示详情对话框
        _showMessageDetail(item);
      },
    );
  }

  // 显示通知公告详情
  void _showAnnouncementDetail(Map<String, dynamic> item) {
    showDialog(
      context: context,
      builder: (context) => AlertDialog(
        title: Text(item['title'] ?? '系统通知'),
        content: SingleChildScrollView(
          child: Text(item['content'] ?? ''),
        ),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(context),
            child: const Text('关闭'),
          ),
        ],
      ),
    );
  }

  // 显示消息详情
  void _showMessageDetail(Map<String, dynamic> item) {
    showDialog(
      context: context,
      builder: (context) => AlertDialog(
        title: Text(item['title'] ?? '消息'),
        content: SingleChildScrollView(
          child: Text(item['content'] ?? ''),
        ),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(context),
            child: const Text('关闭'),
          ),
        ],
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return RefreshIndicator(
      onRefresh: _fetchData,
      child: _isLoading
          ? const Center(child: CircularProgressIndicator())
          : _errorMessage.isNotEmpty
              ? Center(
                  child: Column(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      Text(_errorMessage),
                      const SizedBox(height: 16),
                      ElevatedButton(
                        onPressed: _fetchData,
                        child: const Text('重试'),
                      ),
                    ],
                  ),
                )
              : _announcements.isEmpty && _messages.isEmpty
                  ? const Center(
                      child: Column(
                        mainAxisAlignment: MainAxisAlignment.center,
                        children: [
                          Icon(Icons.inbox, size: 64, color: Colors.grey),
                          SizedBox(height: 16),
                          Text('暂无消息通知', style: TextStyle(color: Colors.grey)),
                        ],
                      ),
                    )
                  : ListView(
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
                        // 通知公告列表
                        if (_announcements.isNotEmpty) ...[
                          Padding(
                            padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
                            child: Text(
                              '系统通知',
                              style: TextStyle(
                                fontSize: 14,
                                color: Colors.grey[600],
                                fontWeight: FontWeight.w500,
                              ),
                            ),
                          ),
                          ..._announcements.map((item) => _buildAnnouncementItem(item as Map<String, dynamic>)),
                        ],
                        // 用户消息列表
                        if (_messages.isNotEmpty) ...[
                          Padding(
                            padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
                            child: Text(
                              '我的消息',
                              style: TextStyle(
                                fontSize: 14,
                                color: Colors.grey[600],
                                fontWeight: FontWeight.w500,
                              ),
                            ),
                          ),
                          ..._messages.map((item) => _buildMessageItem(item as Map<String, dynamic>)),
                        ],
                      ],
                    ),
    );
  }
}
