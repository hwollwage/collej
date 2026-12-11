import 'package:flutter_test/flutter_test.dart';

import 'fake_token_store.dart';

void main() {
  late FakeTokenStore store;

  setUp(() => store = FakeTokenStore());

  group('TokenStore – happy path', () {
    test('save and read access token', () async {
      await store.save('access_abc', 'refresh_xyz');
      expect(await store.readAccess(), 'access_abc');
    });

    test('save and read refresh token', () async {
      await store.save('access_abc', 'refresh_xyz');
      expect(await store.readRefresh(), 'refresh_xyz');
    });

    test('overwrite replaces previous values', () async {
      await store.save('old_access', 'old_refresh');
      await store.save('new_access', 'new_refresh');
      expect(await store.readAccess(), 'new_access');
      expect(await store.readRefresh(), 'new_refresh');
    });
  });

  group('TokenStore – logout clears tokens (M9 regression)', () {
    test('clear removes access token', () async {
      await store.save('access_abc', 'refresh_xyz');
      await store.clear();
      expect(await store.readAccess(), isNull);
    });

    test('clear removes refresh token', () async {
      await store.save('access_abc', 'refresh_xyz');
      await store.clear();
      expect(await store.readRefresh(), isNull);
    });
  });

  group('TokenStore – empty state', () {
    test('readAccess returns null when nothing is stored', () async {
      expect(await store.readAccess(), isNull);
    });

    test('clear is safe when nothing is stored', () async {
      // Should not throw.
      await expectLater(store.clear(), completes);
    });
  });
}
