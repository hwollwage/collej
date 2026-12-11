import 'package:flutter/material.dart';

import 'security/app_config.dart';
import 'security/app_logger.dart';
import 'security/token_store.dart';

void main() {
  AppLogger.debug('App starting – env: ${AppConfig.apiBaseUrl}');
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Secure Mobile Demo',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepPurple),
      ),
      home: const SecureDemoPage(),
    );
  }
}

/// A minimal demo page that illustrates secure token storage.
///
/// Real applications would route to a proper login page and persist the token
/// from a server response rather than a demo string.
class SecureDemoPage extends StatefulWidget {
  const SecureDemoPage({super.key});

  @override
  State<SecureDemoPage> createState() => _SecureDemoPageState();
}

class _SecureDemoPageState extends State<SecureDemoPage> {
  final TokenStore _tokenStore = createDefaultTokenStore();

  String _statusMessage = 'No token stored yet.';

  Future<void> _saveToken() async {
    // In production this value comes from an authenticated server response.
    // Never hardcode real tokens – this is a demo string only.
    await _tokenStore.save('demo_access_token_xyz', 'demo_refresh_token_abc');
    AppLogger.debug('Token saved to secure storage');
    setState(() => _statusMessage = 'Token saved to secure storage ✓');
  }

  Future<void> _readToken() async {
    final access = await _tokenStore.readAccess();
    AppLogger.debug('Token read from secure storage');
    setState(() {
      _statusMessage = access != null
          ? 'Access token present (not shown for security) ✓'
          : 'No token found.';
    });
  }

  Future<void> _clearToken() async {
    await _tokenStore.clear();
    AppLogger.debug('Tokens cleared from secure storage');
    setState(() => _statusMessage = 'Tokens cleared ✓');
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: Theme.of(context).colorScheme.inversePrimary,
        title: const Text('Secure Mobile – Week 15'),
      ),
      body: SingleChildScrollView(
        child: Padding(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.stretch,
          children: [
            const Text(
              'Token Storage Demo',
              style: TextStyle(fontSize: 20, fontWeight: FontWeight.bold),
            ),
            const SizedBox(height: 8),
            Text(
              'API: ${AppConfig.apiBaseUrl}',
              style: const TextStyle(fontSize: 12, color: Colors.grey),
            ),
            const SizedBox(height: 24),
            Card(
              child: Padding(
                padding: const EdgeInsets.all(16.0),
                child: Text(_statusMessage),
              ),
            ),
            const SizedBox(height: 24),
            ElevatedButton.icon(
              onPressed: _saveToken,
              icon: const Icon(Icons.save),
              label: const Text('Save Demo Token (Secure Storage)'),
            ),
            const SizedBox(height: 8),
            ElevatedButton.icon(
              onPressed: _readToken,
              icon: const Icon(Icons.vpn_key),
              label: const Text('Read Token'),
            ),
            const SizedBox(height: 8),
            ElevatedButton.icon(
              onPressed: _clearToken,
              icon: const Icon(Icons.delete_forever),
              label: const Text('Clear Tokens (Logout)'),
              style: ElevatedButton.styleFrom(
                backgroundColor: Colors.red.shade100,
              ),
            ),
            const SizedBox(height: 32),
            const Divider(),
            const SizedBox(height: 16),
            const Text(
              'Security controls active in this build:',
              style: TextStyle(fontWeight: FontWeight.bold),
            ),
            const SizedBox(height: 8),
            const _SecurityBadge(
              label: 'Tokens in Android Keystore / iOS Keychain',
              owasp: 'M9',
            ),
            const _SecurityBadge(
              label: 'No verbose logs in release builds',
              owasp: 'M6',
            ),
            const _SecurityBadge(
              label: 'API URL via --dart-define, not hardcoded',
              owasp: 'M1',
            ),
            const _SecurityBadge(
              label: 'allowBackup=false in AndroidManifest',
              owasp: 'M8',
            ),
            const _SecurityBadge(
              label: 'Cleartext traffic disabled',
              owasp: 'M5',
            ),
          ],
        ),
      ),
      ),
    );
  }
}

class _SecurityBadge extends StatelessWidget {
  const _SecurityBadge({required this.label, required this.owasp});

  final String label;
  final String owasp;

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: const EdgeInsets.symmetric(vertical: 3),
      child: Row(
        children: [
          Container(
            padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
            decoration: BoxDecoration(
              color: Colors.green.shade100,
              borderRadius: BorderRadius.circular(4),
            ),
            child: Text(
              owasp,
              style: const TextStyle(
                fontSize: 11,
                fontWeight: FontWeight.bold,
                color: Colors.green,
              ),
            ),
          ),
          const SizedBox(width: 8),
          Expanded(child: Text(label, style: const TextStyle(fontSize: 13))),
        ],
      ),
    );
  }
}
