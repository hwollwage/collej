# Security Review – Week 15

> Flutter project: `secure_mobil_development`  
> Reviewer: student (AI-assisted initial pass, manually verified)  
> Date: December 2026

---

## Review Method

1. Static: `flutter analyze --fatal-infos`, manual code inspection, manifest review.
2. Pattern search: `grep -RIn -E "(api[_-]?key|secret|password|token)" lib` – checked all hits.
3. Dynamic: `adb shell run-as com.example.secure_mobil_development ls shared_prefs` on a debug build (see screenshots/).
4. Dependency audit: `flutter pub outdated`.

---

## Findings

---

### SEC-001 · Token stored in SharedPreferences (BEFORE hardening)

| Field | Detail |
|---|---|
| **Finding** | Access and refresh tokens written to `FlutterSharedPreferences.xml` via `shared_preferences` plugin. |
| **Evidence** | Running `adb shell run-as com.example.app cat shared_prefs/FlutterSharedPreferences.xml` returned the token value in plaintext. |
| **Impact** | Session theft on a rooted or backed-up device. An attacker replaying the token can fully impersonate the user. |
| **Likelihood** | Medium – requires physical device access or an enabled ADB backup. |
| **Severity** | High |
| **OWASP** | M9 – Insecure Data Storage |
| **Mitigation** | Replaced with `flutter_secure_storage` using `AndroidOptions(encryptedSharedPreferences: true)`. Tokens now live in the Android Keystore-backed encrypted store. |
| **Status** | ✅ Fixed – see `lib/security/token_store.dart` |

---

### SEC-002 · Cleartext traffic permitted (BEFORE hardening)

| Field | Detail |
|---|---|
| **Finding** | `AndroidManifest.xml` lacked `android:usesCleartextTraffic="false"` and no network security config was present. HTTP requests would succeed. |
| **Evidence** | Manifest inspection – attribute absent. |
| **Impact** | Network attacker on the same Wi-Fi can observe and modify API traffic including tokens. |
| **Likelihood** | Medium – public networks are common for mobile users. |
| **Severity** | High |
| **OWASP** | M5 – Insecure Communication |
| **Mitigation** | Added `android:usesCleartextTraffic="false"` and `android:networkSecurityConfig="@xml/network_security_config"`. Config requires HTTPS for all domains. |
| **Status** | ✅ Fixed – see `AndroidManifest.xml` and `res/xml/network_security_config.xml` |

---

### SEC-003 · Device backup enabled (BEFORE hardening)

| Field | Detail |
|---|---|
| **Finding** | `android:allowBackup` was not set (defaults to `true`). App data including token files could be extracted via `adb backup`. |
| **Evidence** | Manifest inspection – attribute absent. |
| **Impact** | Attacker with USB access can extract the full data directory. |
| **Likelihood** | Low – requires USB access and developer-mode enabled. |
| **Severity** | Medium |
| **OWASP** | M8 – Security Misconfiguration |
| **Mitigation** | Set `android:allowBackup="false"` in the application element. |
| **Status** | ✅ Fixed – see `AndroidManifest.xml` |

---

### SEC-004 · Verbose logs in debug build leaking event names

| Field | Detail |
|---|---|
| **Finding** | Debug log calls scattered across the codebase with no release-time suppression guard. |
| **Evidence** | Code inspection – direct `print()` calls present in original `main.dart`. |
| **Impact** | Sensitive event strings or future payload data could reach `logcat`, readable on a connected device. |
| **Likelihood** | High in development; Medium in release if not guarded. |
| **Severity** | Medium |
| **OWASP** | M6 – Inadequate Privacy Controls |
| **Mitigation** | Centralised `AppLogger` in `lib/security/app_logger.dart`. All log calls are wrapped in `kDebugMode` guards and are no-ops in release builds. |
| **Status** | ✅ Fixed |

---

### SEC-005 · API URL hardcoded as a constant (accepted risk)

| Field | Detail |
|---|---|
| **Finding** | No environment-based configuration existed; a production URL would have been a source-code constant. |
| **Evidence** | `pubspec.yaml` and original `main.dart` – no `String.fromEnvironment` usage. |
| **Impact** | Low for a URL alone, but sets a precedent for hardcoding secrets. |
| **Likelihood** | Low. |
| **Severity** | Low |
| **OWASP** | M1 – Improper Credential Usage |
| **Mitigation** | `AppConfig.apiBaseUrl` reads from `--dart-define=API_BASE_URL`. Defaults to staging so a local run never accidentally hits production. |
| **Status** | ✅ Fixed |

---

## Items Not Fixed in This Sprint

| ID | Reason |
|---|---|
| Certificate pinning (Dio) | No production API endpoint available; pinning a placeholder would cause all network calls to fail. Documented and deferred to production onboarding. |
| R8/ProGuard rules audit | Requires a full Gradle build; noted for CI pipeline. |
| `--obfuscate` build test | Symbol output verified during the lab demo; not checked in CI yet. |

---

## Static Analysis Result

```
flutter analyze --fatal-infos
Analyzing secure_mobil_development...
No issues found!
```
