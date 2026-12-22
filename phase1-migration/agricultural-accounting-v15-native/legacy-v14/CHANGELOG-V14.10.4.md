# V14.10.4 — Android printing and independent procurement back behavior

- Reworked Procurement Portal printing to use an isolated print iframe, avoiding popup blockers and conflicts with global application print styles. Added detection for an explicitly supplied native Android/Capacitor print bridge and a same-WebView fallback.
- Unified legacy Capacitor back handling with the central back dispatcher to prevent competing listeners.
- Main-system Back remains step-by-step through visited tabs and asks for exit confirmation at Home.
- Procurement Portal Back now asks for app-exit confirmation from every portal page; it no longer returns to the main system or traverses portal pages.
- Exit is requested only after the user presses “موافق”, through the Capacitor App plugin (with legacy/Cordova fallback).
- Kept `index.html` and `www/index.html` synchronized.

Note: actual Android system print UI must be verified in a built APK on a device. If the WebView does not expose print APIs and no native print bridge is installed, the app will display a clear warning rather than claiming that printing succeeded.
