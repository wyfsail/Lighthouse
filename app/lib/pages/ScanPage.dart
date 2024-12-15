import 'package:flutter/material.dart';
import 'package:mobile_scanner/mobile_scanner.dart';

import 'WebViewPage.dart';

class ScanPage extends StatefulWidget {
  const ScanPage({super.key});

  @override
  State<ScanPage> createState() => _ScanPageState();
}

class _ScanPageState extends State<ScanPage>
    with SingleTickerProviderStateMixin {
  late MobileScannerController controller;
  bool isFlashOn = false;
  double _currentZoom = 0.0;
  final double _maxZoom = 4.0;

  // 添加动画控制器
  late AnimationController _animationController;
  Rect? _scanRect;
  bool _isAnimating = false;

  @override
  void initState() {
    super.initState();
    controller = MobileScannerController(
      // 初始化时设置自动对焦
      detectionSpeed: DetectionSpeed.normal,
      facing: CameraFacing.back,
      torchEnabled: false,
    );

    // 初始化动画控制器
    _animationController = AnimationController(
      vsync: this,
      duration: const Duration(milliseconds: 500),
    );

    _animationController.addStatusListener((status) {
      if (status == AnimationStatus.completed) {
        setState(() {
          _isAnimating = false;
          _scanRect = null;
        });
        _handleNextStep();
      }
    });
  }

  @override
  void dispose() {
    _animationController.dispose();
    controller.dispose();
    super.dispose();
  }

  // 根据二维码大小调整焦距
  void _adjustZoom(Barcode barcode) {
    if (barcode.corners.isEmpty) return;

    // 计算二维码在屏幕中的大小比例
    final corners = barcode.corners!;
    double width = (corners[1].dx - corners[0].dx).abs();
    double height = (corners[2].dy - corners[0].dy).abs();
    double size = width * height;
    double screenSize =
        MediaQuery.of(context).size.width * MediaQuery.of(context).size.height;
    double ratio = size / screenSize;

    // 根据比例调整焦距
    double targetZoom;
    if (ratio < 0.01) {
      // 二维码太小，需要放大
      targetZoom = _currentZoom + 0.5;
    } else if (ratio > 0.1) {
      // 二维码太大，需要缩小
      targetZoom = _currentZoom - 0.5;
    } else {
      // 大小适中，保持当前焦距
      return;
    }

    // 确保焦距在有效范围内
    targetZoom = targetZoom.clamp(0.0, _maxZoom);
    if (targetZoom != _currentZoom) {
      _currentZoom = targetZoom;
      controller.setZoomScale(targetZoom);
    }
  }

  // 处理扫描结果并播放动画
  void _handleScanWithAnimation(Barcode barcode) {
    if (_isAnimating) return;

    if (barcode.corners.isEmpty || barcode.rawValue == null) {
      _adjustZoom(barcode);
      return;
    }

    // 设置扫描区域矩形
    final corners = barcode.corners!;
    _scanRect = Rect.fromPoints(
      corners[0],
      Offset(
        corners[1].dx,
        corners[2].dy,
      ),
    );

    setState(() {
      _isAnimating = true;
    });

    controller.stop();
    _animationController.forward(from: 0.0);
  }

  // 动画完成后处理下一步
  void _handleNextStep() {
    if (_scanRect != null) {
      final code = _barcodeValue;
      _handleScanResult(code);
    }
  }

  String _barcodeValue = '';

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.black,
      body: Stack(
        children: [
          // 用 GestureDetector 包装 MobileScanner
          GestureDetector(
            onScaleUpdate: (ScaleUpdateDetails details) {
              // 处理缩放手势
              if (details.scale != 1.0) {
                // 计算目标缩放值
                double targetZoom = _currentZoom * details.scale;
                // 确保在有效范围内
                targetZoom = targetZoom.clamp(0.0, _maxZoom);
                if (targetZoom != _currentZoom) {
                  setState(() {
                    _currentZoom = targetZoom;
                  });
                  controller.setZoomScale(targetZoom);
                }
              }
            },
            child: MobileScanner(
              controller: controller,
              onDetect: (capture) {
                final List<Barcode> barcodes = capture.barcodes;
                if (barcodes.isNotEmpty) {
                  final barcode = barcodes.first;
                  if (barcode.rawValue != null) {
                    _barcodeValue = barcode.rawValue!;
                    _handleScanWithAnimation(barcode);
                  }
                }
              },
            ),
          ),
          // 扫描动画层
          if (_isAnimating && _scanRect != null)
            AnimatedBuilder(
              animation: _animationController,
              builder: (context, child) {
                return CustomPaint(
                  painter: ScanSuccessAnimationPainter(
                    rect: _scanRect!,
                    progress: _animationController.value,
                  ),
                  child: const SizedBox.expand(),
                );
              },
            ),
          // 扫描框遮罩
          _buildScanOverlay(),
          // 顶部操作栏
          Positioned(
            top: MediaQuery.of(context).padding.top,
            left: 0,
            right: 0,
            child: Container(
              height: 44,
              padding: const EdgeInsets.symmetric(horizontal: 8),
              child: Row(
                children: [
                  IconButton(
                    icon: const Icon(Icons.arrow_back_ios,
                        color: Colors.white, size: 20),
                    padding: EdgeInsets.zero,
                    constraints: const BoxConstraints(),
                    onPressed: () => Navigator.pop(context),
                  ),
                  const Expanded(
                    child: Text(
                      '扫一扫',
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        color: Colors.white,
                        fontSize: 16,
                        fontWeight: FontWeight.w500,
                      ),
                    ),
                  ),
                  IconButton(
                    icon: Icon(
                      isFlashOn ? Icons.flash_on : Icons.flash_off,
                      color: Colors.white,
                      size: 20,
                    ),
                    padding: EdgeInsets.zero,
                    constraints: const BoxConstraints(),
                    onPressed: () {
                      setState(() {
                        isFlashOn = !isFlashOn;
                        controller.toggleTorch();
                      });
                    },
                  ),
                ],
              ),
            ),
          ),
          // 底部提示文字
          const Positioned(
            bottom: 120,
            left: 0,
            right: 0,
            child: Text(
              '将二维码放入框内，即可自动扫描',
              textAlign: TextAlign.center,
              style: TextStyle(
                color: Colors.white70,
                fontSize: 14,
              ),
            ),
          ),
        ],
      ),
    );
  }

  Widget _buildScanOverlay() {
    return CustomPaint(
      painter: ScanOverlayPainter(),
      child: const SizedBox.expand(),
    );
  }

  void _handleScanResult(String code) {
    if (code.startsWith('https://sso.tecgui.cn')) {
      // 显示授权电脑登录界面
      showDialog(
        context: context,
        builder: (context) => Dialog(
          shape: RoundedRectangleBorder(
            borderRadius: BorderRadius.circular(12),
          ),
          child: Container(
            width: 280,
            padding: const EdgeInsets.all(20),
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                // 头像/Logo
                Container(
                  width: 60,
                  height: 60,
                  decoration: const BoxDecoration(
                    shape: BoxShape.circle,
                    color: Color(0xFF07C160),
                  ),
                  child:
                      const Icon(Icons.computer, color: Colors.white, size: 40),
                ),
                const SizedBox(height: 16),

                // 设备名称
                const Text(
                  "Windows 设备",
                  style: TextStyle(
                    fontSize: 18,
                    fontWeight: FontWeight.bold,
                  ),
                ),
                const SizedBox(height: 16),

                // 提示文本
                const Text(
                  "请确认是否登录以下设备",
                  style: TextStyle(
                    color: Colors.black54,
                    fontSize: 14,
                  ),
                ),
                const SizedBox(height: 12),

                // 设备信息
                Container(
                  padding: const EdgeInsets.all(12),
                  decoration: BoxDecoration(
                    color: Colors.grey[100],
                    borderRadius: BorderRadius.circular(8),
                  ),
                  child: Row(
                    children: [
                      const Icon(Icons.security,
                          color: Color(0xFF07C160), size: 18),
                      const SizedBox(width: 8),
                      Expanded(
                        child: Text(
                          code,
                          style: const TextStyle(
                            fontSize: 12,
                            color: Colors.black54,
                          ),
                          maxLines: 2,
                          overflow: TextOverflow.ellipsis,
                        ),
                      ),
                    ],
                  ),
                ),

                const SizedBox(height: 24),

                // 按钮组
                Row(
                  children: [
                    Expanded(
                      child: TextButton(
                        onPressed: () {
                          Navigator.pop(context);
                          controller.start();
                        },
                        child: const Text(
                          "取消",
                          style: TextStyle(color: Colors.black54),
                        ),
                      ),
                    ),
                    const SizedBox(width: 12),
                    Expanded(
                      child: ElevatedButton(
                        onPressed: () {
                          // TODO: 处理授权确认逻辑
                          Navigator.pop(context);
                          Navigator.pop(context);
                        },
                        style: ElevatedButton.styleFrom(
                          backgroundColor: const Color(0xFF07C160),
                          padding: const EdgeInsets.symmetric(vertical: 12),
                        ),
                        child: const Text("确认登录"),
                      ),
                    ),
                  ],
                ),
              ],
            ),
          ),
        ),
      );
    } else {
      // 使用 WebView 打开其他链接
      Navigator.push(
        context,
        MaterialPageRoute(
          builder: (context) => WebViewPage(url: code),
        ),
      ).then((_) {
        controller.start(); // 返回后重新开始扫描
      });
    }
  }
}

class ScanOverlayPainter extends CustomPainter {
  @override
  void paint(Canvas canvas, Size size) {
    final width = size.width;
    final height = size.height;
    final scanAreaSize = width * 0.7;
    final left = (width - scanAreaSize) / 2;
    final top = (height - scanAreaSize) / 2;

    // 绘制半透明背景
    final backgroundPaint = Paint()..color = Colors.black54;
    canvas.drawPath(
      Path.combine(
        PathOperation.difference,
        Path()..addRect(Rect.fromLTWH(0, 0, width, height)),
        Path()
          ..addRRect(
            RRect.fromRectAndRadius(
              Rect.fromLTWH(left, top, scanAreaSize, scanAreaSize),
              const Radius.circular(12),
            ),
          ),
      ),
      backgroundPaint,
    );

    // 绘制扫描框边框
    final borderPaint = Paint()
      ..color = Colors.white
      ..style = PaintingStyle.stroke
      ..strokeWidth = 1;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        Rect.fromLTWH(left, top, scanAreaSize, scanAreaSize),
        const Radius.circular(12),
      ),
      borderPaint,
    );

    // 绘制四个角
    final cornerPaint = Paint()
      ..color = Colors.greenAccent
      ..style = PaintingStyle.stroke
      ..strokeWidth = 2;

    final cornerLength = scanAreaSize * 0.1;

    // 左上角
    canvas.drawPath(
      Path()
        ..moveTo(left, top + cornerLength)
        ..lineTo(left, top)
        ..lineTo(left + cornerLength, top),
      cornerPaint,
    );

    // 右上角
    canvas.drawPath(
      Path()
        ..moveTo(left + scanAreaSize - cornerLength, top)
        ..lineTo(left + scanAreaSize, top)
        ..lineTo(left + scanAreaSize, top + cornerLength),
      cornerPaint,
    );

    // 右下角
    canvas.drawPath(
      Path()
        ..moveTo(left + scanAreaSize, top + scanAreaSize - cornerLength)
        ..lineTo(left + scanAreaSize, top + scanAreaSize)
        ..lineTo(left + scanAreaSize - cornerLength, top + scanAreaSize),
      cornerPaint,
    );

    // 左下角
    canvas.drawPath(
      Path()
        ..moveTo(left + cornerLength, top + scanAreaSize)
        ..lineTo(left, top + scanAreaSize)
        ..lineTo(left, top + scanAreaSize - cornerLength),
      cornerPaint,
    );
  }

  @override
  bool shouldRepaint(covariant CustomPainter oldDelegate) => false;
}

// 添加扫描成功动画绘制器
class ScanSuccessAnimationPainter extends CustomPainter {
  final Rect rect;
  final double progress;

  ScanSuccessAnimationPainter({
    required this.rect,
    required this.progress,
  });

  @override
  void paint(Canvas canvas, Size size) {
    final paint = Paint()
      ..color = Colors.green.withOpacity(0.3)
      ..style = PaintingStyle.fill;

    // 绘制扫描区域高亮效果
    canvas.drawRect(rect, paint);

    // 绘制边框动画
    final borderPaint = Paint()
      ..color = Colors.green
      ..style = PaintingStyle.stroke
      ..strokeWidth = 3.0;

    final animatedRect = Rect.lerp(
      rect,
      rect.inflate(20),
      progress,
    )!;

    canvas.drawRect(animatedRect, borderPaint);

    // 绘制四角动画
    final cornerPaint = Paint()
      ..color = Colors.green
      ..style = PaintingStyle.stroke
      ..strokeWidth = 4.0;

    final cornerLength = 20.0;
    final opacity = (1 - progress).clamp(0.0, 1.0);
    cornerPaint.color = Colors.green.withOpacity(opacity);

    // 左上角
    canvas.drawPath(
      Path()
        ..moveTo(animatedRect.left, animatedRect.top + cornerLength)
        ..lineTo(animatedRect.left, animatedRect.top)
        ..lineTo(animatedRect.left + cornerLength, animatedRect.top),
      cornerPaint,
    );

    // 右上角
    canvas.drawPath(
      Path()
        ..moveTo(animatedRect.right - cornerLength, animatedRect.top)
        ..lineTo(animatedRect.right, animatedRect.top)
        ..lineTo(animatedRect.right, animatedRect.top + cornerLength),
      cornerPaint,
    );

    // 右下角
    canvas.drawPath(
      Path()
        ..moveTo(animatedRect.right, animatedRect.bottom - cornerLength)
        ..lineTo(animatedRect.right, animatedRect.bottom)
        ..lineTo(animatedRect.right - cornerLength, animatedRect.bottom),
      cornerPaint,
    );

    // 左下角
    canvas.drawPath(
      Path()
        ..moveTo(animatedRect.left + cornerLength, animatedRect.bottom)
        ..lineTo(animatedRect.left, animatedRect.bottom)
        ..lineTo(animatedRect.left, animatedRect.bottom - cornerLength),
      cornerPaint,
    );
  }

  @override
  bool shouldRepaint(covariant CustomPainter oldDelegate) => true;
}
