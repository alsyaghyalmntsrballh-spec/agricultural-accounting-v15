# V14.10.5 — Native printing and Google Play build preparation

- Added the Capacitor 7-compatible native Printer plugin dependency and routed Procurement Portal print jobs to Android PrintManager through `printHtml`. Browser printing remains as a web fallback.
- Removed a duplicate Capacitor App back-button listener; the central back dispatcher remains the sole handler.
- Added reproducible GitHub Actions build workflow that generates the Android project, syncs native plugins, configures compile/target API 36, and produces APK/AAB build artifacts.
- Added Android preparation script setting versionCode 141005 and versionName 14.10.5.
- Existing local database keys and application data structures are unchanged.

Build outputs still require on-device acceptance testing. A release AAB must be signed with the developer's own Play App Signing upload key before upload.
