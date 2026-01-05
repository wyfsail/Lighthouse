// lib/pages/Application.dart (应用列表页面 - 减压空间)
import 'package:flutter/material.dart';
import 'RelaxSpace.dart';

class ApplicationPage extends StatelessWidget {
  ApplicationPage({super.key});

  @override
  Widget build(BuildContext context) {
    // 直接返回减压空间页面
    return const RelaxSpacePage();
  }
}
