import 'package:flutter/services.dart';

import 'auto_start_platform_interface.dart';

class MethodChannelAutoStart extends AutoStartPlatform {
  final methodChannel = const MethodChannel('auto_start');

  @override
  Future<bool> isAvailable() async {
    return (await methodChannel.invokeMethod<bool>("isAvailable")) ?? false;
  }

  @override
  Future<void> permitAutoStart() {
    return methodChannel.invokeMethod("permitAutoStart");
  }
}
