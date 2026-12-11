import 'package:flutter_test/flutter_test.dart';

import 'package:secure_mobil_development/main.dart';

void main() {
  testWidgets('SecureDemoPage renders token storage UI', (tester) async {
    await tester.pumpWidget(const MyApp());
    await tester.pumpAndSettle();

    expect(find.text('Secure Mobile – Week 15'), findsOneWidget);

    expect(find.text('No token stored yet.'), findsOneWidget);

    expect(find.text('Save Demo Token (Secure Storage)'), findsOneWidget);
    expect(find.text('Read Token'), findsOneWidget);
    expect(find.text('Clear Tokens (Logout)'), findsOneWidget);
  });
}
