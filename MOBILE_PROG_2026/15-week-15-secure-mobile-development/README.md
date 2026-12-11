# Week 15 – Secure Mobile Development

Flutter project demonstrating systematic security hardening aligned with the
**OWASP Mobile Top 10 (2024)**.

---

## Objectives

- Identify risks in a Flutter application using a structured threat model.
- Store tokens securely using OS-backed storage (Android Keystore / iOS Keychain).
- Eliminate cleartext traffic and harden Android configuration.
- Suppress sensitive log output in release builds.
- Supply environment configuration at build time, not as hardcoded constants.
- Document findings, fixes, and residual risks.

## Scope

This project is a standalone demo app. It does not connect to a live backend.
All token values used in the demo are placeholder strings with no real authority.

## Result Summary

Five security findings were identified and fixed. One risk (certificate pinning)
was accepted with justification because no production API endpoint exists yet.
See [`docs/security-review.md`](docs/security-review.md) for full finding details.

---

## Project Structure

```
.
├── lib/
│   ├── main.dart                   # App entry point and demo UI
│   └── security/
│       ├── token_store.dart        # Secure storage abstraction (M9)
│       ├── app_logger.dart         # Release-safe logging (M6)
│       ├── app_config.dart         # Build-time configuration (M1)
│       └── pinned_dio.dart         # Certificate-pinning helper (M5)
├── android/app/src/main/
│   ├── AndroidManifest.xml         # allowBackup=false, usesCleartextTraffic=false (M8, M5)
│   └── res/xml/network_security_config.xml  # HTTPS-only network policy
├── test/
│   ├── fake_token_store.dart       # In-memory test double
│   └── token_store_test.dart       # Unit tests for TokenStore contract
├── docs/
│   ├── threat-model.md
│   ├── security-review.md
│   └── risk-register.md
└── screenshots/                    # Redacted evidence (see security-review.md)
```

---

## Hardening Applied

| Fix | File(s) | OWASP |
|---|---|---|
| Tokens stored in Android Keystore via `flutter_secure_storage` | `lib/security/token_store.dart` | M9 |
| Cleartext traffic disabled + network security config | `AndroidManifest.xml`, `res/xml/network_security_config.xml` | M5 |
| Device backup disabled | `AndroidManifest.xml` | M8 |
| Log output suppressed in release builds | `lib/security/app_logger.dart` | M6 |
| API URL supplied via `--dart-define`, not hardcoded | `lib/security/app_config.dart` | M1 |

---

## Running the Tests

```bash
flutter test
```

All tests use `FakeTokenStore` and require no device or platform channel.

## Running the App

```bash
flutter run --dart-define=API_BASE_URL=https://staging.example.ac.id
```

## Building a Hardened Release

```bash
flutter build appbundle --release \
  --dart-define=API_BASE_URL=https://api.example.ac.id \
  --dart-define=IS_PRODUCTION=true \
  --obfuscate \
  --split-debug-info=build/symbols
```

Keep the `build/symbols/` directory to symbolicate production crash stack traces.

---

## Reflection

**Which risk has the greatest impact?**  
Tokens in plain SharedPreferences (R-01). A rooted device or an enabled ADB
backup exposes the full session, allowing complete account takeover with no
server-side indication.

**Which control was missing and how was it prioritised?**  
Secure storage was absent entirely. It was treated as the first fix because it
directly enables session theft and is straightforward to implement without
breaking application behaviour.

**Which AI output was rejected after verification?**  
The initial AI review suggested adding `FLAG_SECURE` to prevent screenshots of
the demo page. This is valid for a real login or payment screen, but the demo
page contains no sensitive data. The recommendation was noted in the risk
register and deferred to when real data screens exist.

**Which residual risk was accepted and why?**  
Certificate pinning (R-07) was accepted because there is no production
certificate to pin against. The compensating control (HTTPS + system CA trust
only) provides adequate protection for a demo app, and the pinning
infrastructure (`buildPinnedDio`) is in place for when a production endpoint
is available.
