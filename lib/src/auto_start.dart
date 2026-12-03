import 'auto_start_platform_interface.dart';

class AutoStart {
  Future<bool> isAvailable() async {
    return AutoStartPlatform.instance.isAvailable();
  }

  Future<void> permitAutoStart() async {
    await AutoStartPlatform.instance.permitAutoStart();
  }
}
