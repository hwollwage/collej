import 'dart:developer' as developer;

import 'package:flutter/foundation.dart';

class AppLogger {
  const AppLogger._();

  static void debug(String message, {String name = 'app'}) {
    if (kDebugMode) {
      developer.log(message, name: name);
    }
  }

  static void error(
    String message, {
    Object? error,
    StackTrace? stackTrace,
    String name = 'app.error',
  }) {
    if (kDebugMode) {
      developer.log(message, name: name, error: error, stackTrace: stackTrace);
    } else {
      developer.log(message, name: name);
    }
  }
}
