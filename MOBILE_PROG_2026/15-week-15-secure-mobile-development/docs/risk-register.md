# Risk Register – Week 15

> Updated: December 2026

---

## Residual Risk Summary

| Risk ID | Description | Initial Level | Control Applied | Residual Level | Status |
|---|---|---|---|---|---|
| R-01 | Token in SharedPreferences | Critical | `flutter_secure_storage` with Keystore | Low | Closed |
| R-02 | Cleartext HTTP traffic | High | `usesCleartextTraffic=false` + network config | Low | Closed |
| R-03 | Tokens written to debug log | High | `AppLogger` release-mode no-op | Low | Closed |
| R-04 | API URL hardcoded | Medium | `AppConfig` via `--dart-define` | Negligible | Closed |
| R-05 | Backup enabled + ADB | Medium | `allowBackup=false` | Low | Closed |
| R-06 | Outdated dependencies | Medium | Manual audit this sprint | Low | Monitored |
| R-07 | No certificate pinning | Medium | Deferred (no production endpoint) | Medium | **Accepted** |
| R-08 | No obfuscation in CI pipeline | Low | Manual build verified | Low | Monitored |

---

## Accepted Risks

### R-07 – Certificate Pinning Not Implemented

**Justification:**  
The application has no production API endpoint yet. Pinning a demo or staging certificate would break all network calls the moment that certificate is rotated, and the rotation process itself has not been designed. Implementing pinning against a real certificate requires coordination with the backend team and a clear rotation plan.

**Controls compensating for this acceptance:**  
- HTTPS is enforced; standard CA validation is active.  
- Network security config restricts trust to the system CA store (no user CAs).  
- The `buildPinnedDio` function in `lib/security/pinned_dio.dart` is ready to be wired in once the production certificate is available.

**Review trigger:** This risk must be re-evaluated before any production release of the application.

---

## Monitoring Plan

| Item | Frequency | Owner |
|---|---|---|
| `flutter pub outdated` dependency scan | Every sprint | Developer |
| Manifest permission review after new feature | Per feature | Developer |
| `flutter analyze --fatal-infos` | Every CI run | CI pipeline |
| Certificate expiry check (once pinning is active) | 90 days before expiry | Ops |
