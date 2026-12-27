#!/bin/sh
set -e
cd "$(dirname "$0")"
J=/usr/lib/android-sdk/platforms/android-23/android.jar
rm -rf obj classes.dex u.apk a.apk; mkdir obj
javac --release 8 -cp $J -d obj src/com/example/dmonly/Main.java
dalvik-exchange --dex --output=classes.dex obj
aapt package -f -M AndroidManifest.xml -A assets -I $J -F u.apk
aapt add u.apk classes.dex
zipalign -f 4 u.apk a.apk
apksigner sign --ks k.jks --ks-pass pass:android --out JustMsg.apk a.apk
apksigner verify JustMsg.apk
