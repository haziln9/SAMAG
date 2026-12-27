# JustMsg 1.2
Offline messaging prototype: a WebView app. UI in `assets/index.html`, Android shell in `src/`.

## Build (Ubuntu 24)
    sudo apt install default-jdk-headless aapt apksigner zipalign dalvik-exchange android-sdk-platform-23
    sh build.sh

## Install / deploy
Copy `JustMsg.apk` to an Android 6+ phone and open it. No environment variables or server.

## Signing
Keep `k.jks` private: updates must be signed with it. It uses a test password, so make a new key before publishing.

## Not included (needs a backend)
Accounts, friends, real-time delivery, typing/seen status.
