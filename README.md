# Unlimited Claude AI — Android

Android WebView app wrapper for the supplied Claude.html web app.

## Get the APK
1. Open the **Actions** tab in this repository.
2. Select **Build Android APK**.
3. Open the latest successful run.
4. Download **UnlimitedClaudeAI-debug-apk** under Artifacts.
5. Extract the ZIP and install app-debug.apk on your Android phone. Android may ask you to allow installation from your browser or file manager.

## Build
The GitHub Actions workflow compiles a debug APK on every push to main. It uses JDK 17, Gradle 8.9 and Android SDK 35.

To build locally, open this repository in Android Studio and run the Gradle task `assembleDebug`.

## App behaviour
The original HTML is bundled in app/src/main/assets/index.html and loaded using AndroidX WebViewAssetLoader on an HTTPS app-assets origin. This avoids opening the HTML as a file:// URL, which can fail browser CORS/security checks.

## Important limitations
The app uses the original project's Puter.js authentication and services. It does not bypass Anthropic or Puter limits and does not guarantee unlimited or permanently free Claude access. Available models, quotas, pricing and terms are controlled by Puter and may change. Authenticate only with an account you control.
