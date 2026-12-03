import 'package:plugin_platform_interface/plugin_platform_interface.dart';

import 'auto_start_method_channel.dart';

abstract class AutoStartPlatform extends PlatformInterface {
  AutoStartPlatform() : super(token: _token);

  static final Object _token = Object();

  static AutoStartPlatform _instance = MethodChannelAutoStart();

  static AutoStartPlatform get instance => _instance;

  static set instance(AutoStartPlatform instance) {
    PlatformInterface.verifyToken(instance, _token);
    _instance = instance;
  }

  Future<bool> isAvailable();

  Future<void> permitAutoStart();
}
