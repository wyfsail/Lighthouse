import 'package:flutter/material.dart';
import 'package:mobile_scanner/mobile_scanner.dart';
import 'package:webview_flutter/webview_flutter.dart';

class ScanPage extends StatefulWidget {
  const ScanPage({super.key});

  @override
  State<ScanPage> createState() => _ScanPageState();
}

class _ScanPageState extends State<ScanPage> {
  late MobileScannerController controller;
  bool isFlashOn = false;
  double _currentZoom = 0.0;
  final double _maxZoom = 4.0;

  @override
  void initState() {
    super.initState();
    controller = MobileScannerController(
      // 初始化时设置自动对焦
      detectionSpeed: DetectionSpeed.normal,
      facing: CameraFacing.back,
      torchEnabled: false,
    );
  }

  @override
  void dispose() {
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
      // 二��码太小，需要放大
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

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.black,
      body: Stack(
        children: [
          // 扫码预览
          MobileScanner(
            controller: controller,
            onDetect: (capture) {
              final List<Barcode> barcodes = capture.barcodes;
              if (barcodes.isNotEmpty) {
                final barcode = barcodes.first;
                // 如果没有识别到内容，尝试调整焦距
                if (barcode.rawValue == null) {
                  _adjustZoom(barcode);
                } else {
                  controller.stop();
                  _handleScanResult(barcode.rawValue!);
                }
              }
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
        builder: (context) => AlertDialog(
          title: const Text('授权登录'),
          content: Column(
            mainAxisSize: MainAxisSize.min,
            children: [
              const Text('是否授权登录该设备？'),
              const SizedBox(height: 8),
              Text(code,
                  style: const TextStyle(fontSize: 12, color: Colors.grey)),
            ],
          ),
          actions: [
            TextButton(
              onPressed: () {
                Navigator.pop(context);
                controller.start();
              },
              child: const Text('取消'),
            ),
            TextButton(
              onPressed: () {
                // 这里添加授权登录的处理逻辑
                Navigator.pop(context);
                Navigator.pop(context);
              },
              child: const Text('确认授权'),
            ),
          ],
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

class WebViewPage extends StatefulWidget {
  final String url;

  const WebViewPage({super.key, required this.url});

  @override
  State<WebViewPage> createState() => _WebViewPageState();
}

class _WebViewPageState extends State<WebViewPage> {
  late final WebViewController controller;
  bool isLoading = true;

  @override
  void initState() {
    super.initState();
    controller = WebViewController()
      ..setJavaScriptMode(JavaScriptMode.unrestricted)
      ..setNavigationDelegate(
        NavigationDelegate(
          onPageStarted: (String url) {
            setState(() {
              isLoading = true;
            });
          },
          onPageFinished: (String url) {
            setState(() {
              isLoading = false;
            });
          },
        ),
      )
      ..loadRequest(Uri.parse(widget.url));
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('网页浏览'),
        leading: IconButton(
          icon: const Icon(Icons.arrow_back),
          onPressed: () => Navigator.pop(context),
        ),
      ),
      body: Stack(
        children: [
          WebViewWidget(controller: controller),
          if (isLoading)
            const Center(
              child: CircularProgressIndicator(),
            ),
        ],
      ),
    );
  }
}
