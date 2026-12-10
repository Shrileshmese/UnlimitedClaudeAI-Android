# Unlimited Claude AI — Android

Android WebView wrapper for the supplied Claude.html app.

## Build APK
GitHub Actions builds a debug APK on every push to `main` or `master`. Open the Actions tab, choose **Build Android APK**, then download the `UnlimitedClaudeAI-debug-apk` artifact from a successful run.

## Local build
Open this folder in Android Studio (JDK 17, Android SDK 35) and run `assembleDebug`.

## Important
This app embeds the original third-party web app and uses Puter.js authentication/services. It does not provide or guarantee unlimited Claude usage; availability, limits and terms are controlled by the service provider. Never enter sensitive credentials into an app you do not trust.
