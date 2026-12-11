# Threat Model – Secure Mobile Development Demo

> Week 15 · Applied Bachelor Informatics Engineering · Polinema

---

## 1. What are we protecting?

| Asset | Sensitivity | Description |
|---|---|---|
| Access token | Restricted | Short-lived JWT that authorises every API call. |
| Refresh token | Restricted | Long-lived token used to renew the access token. |
| User preferences | Internal | Non-sensitive UI state (theme, language). |
| API base URL | Internal | Configured at build time; not a secret but should not point to unintended endpoints. |
| Application binary | Internal | Release APK/AAB; must resist basic reverse engineering. |

---

## 2. Who might misuse it?

| Actor | Motivation | Access Level |
|---|---|---|
| Malicious user with rooted device | Session theft | Physical access to device storage |
| Network attacker on public Wi-Fi | Credential interception | Network path between app and server |
| Supply-chain attacker | Malicious dependency | Build-time code injection |
| Insider / developer | Accidental credential leak | Source code and CI/CD logs |

---

## 3. Attack paths

| Path | Mechanism | OWASP M-category |
|---|---|---|
| Plain shared preferences | Tokens readable on rooted device | M9 |
| Cleartext HTTP | Tokens intercepted in transit | M5 |
| Debug logs | Token/personal data written to logcat | M6 |
| Hardcoded API key in source | Key extracted from binary or Git history | M1 |
| Debuggable release build | App memory inspected via ADB | M8 |
| Backup-enabled manifest | App data extracted via `adb backup` | M8 |
| Outdated dependencies | Known CVEs in transitive packages | M2 |

---

## 4. Controls selected

| Control | Attack path mitigated | Priority |
|---|---|---|
| `flutter_secure_storage` with Android Keystore / iOS Keychain | M9 | High |
| `android:allowBackup="false"` in AndroidManifest | M8 | High |
| `android:usesCleartextTraffic="false"` + network security config | M5 | High |
| `AppLogger` no-op in release builds | M6 | High |
| `AppConfig` via `--dart-define`, not hardcoded | M1 | Medium |
| `--obfuscate --split-debug-info` on release builds | M7 | Medium |
| Regular `flutter pub outdated` audit | M2 | Medium |

---

## 5. Initial risk levels (before hardening)

| Risk ID | Description | Likelihood | Impact | Level |
|---|---|---|---|---|
| R-01 | Token in SharedPreferences | High | High | Critical |
| R-02 | Cleartext traffic allowed | Medium | High | High |
| R-03 | Tokens written to debug log | Medium | High | High |
| R-04 | API key hardcoded in Dart | Low | High | Medium |
| R-05 | Debuggable release + ADB backup | Low | Medium | Medium |
| R-06 | Outdated dependencies with CVEs | Low | Medium | Medium |
