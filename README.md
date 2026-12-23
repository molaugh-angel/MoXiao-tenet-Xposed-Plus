# MoXiao Xposed Plus

An Android companion app and modern LSPosed module skeleton.

## Current status

- Android/Kotlin application scaffold is present.
- Local CommonMark Markdown preview is implemented.
- Modern libxposed API 102 entry point and module metadata are registered.
- LSPosed scope is limited to QQ (`com.tencent.mobileqq`) and WeChat (`com.tencent.mm`).
- GitHub Actions is configured to build a debug APK and upload it as an artifact.

**Important:** The LSPosed entry point currently performs no app-specific hooks. QQ/WeChat message handling, anti-revoke behavior, and temporary-media behavior are not implemented. They require separate compatibility work and careful privacy review.

## Build

The workflow in `.github/workflows/build.yml` runs on pushes to `main`, pull requests, or manual dispatch. The APK is expected at `app/build/outputs/apk/debug/app-debug.apk`.

## Compatibility

The companion app has `minSdk 26` (Android 8.0). Current LSPosed v2.x runtime support starts at Android 9 (API 28), and this project targets Modern Xposed API 102. Installing the companion app on API 26–27 does not imply LSPosed runtime compatibility.

## Privacy and safety

Markdown preview is processed locally. Future app integrations must be transparent, opt-in, narrowly scoped, and local-only. This project will not include covert collection or remote export of private conversations or temporary media.

## Developer

moxiao9414
