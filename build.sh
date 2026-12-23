#!/data/user/0/ai.antigem/files/usr/bin/bash
set -euo pipefail
cd "$(dirname "$0")"

MODE="${1:-full}"
ANDROID_JAR="/data/user/0/ai.antigem/files/usr/tmp/android-33.jar"
AAPT2="/data/user/0/ai.antigem/files/usr/bin/aapt2"
JAVAC="/data/user/0/ai.antigem/files/usr/bin/javac"
D8="/data/user/0/ai.antigem/files/usr/bin/d8"
APKSIGNER="/data/user/0/ai.antigem/files/usr/bin/apksigner"
ZIPALIGN="/data/user/0/ai.antigem/files/usr/bin/zipalign"

BUILD=build
rm -rf "$BUILD"
mkdir -p "$BUILD/gen" "$BUILD/classes" "$BUILD/apk" "$BUILD/obj"

if [ "$MODE" = "lite" ]; then
  # Lite build: no Accessibility service, no MediaProjection, phone-only transfers
  cp -r app/src/lite/res "$BUILD/res"
  cp app/src/lite/res/values/strings.xml "$BUILD/res/values/strings.xml"
  cp -r app/src/lite/java "$BUILD/src"
  MANIFEST=app/src/lite/AndroidManifest.xml
  KEYSTORE=keystore/linkctrl-lite.jks
  KS_PASS="linkctrl2026lite"
  KEY_PASS="linkctrl2026lite"
  KEY_ALIAS=linkctrl
  OUT="$BUILD/Dropify-Lite.apk"
  echo "==> Mode: LITE (phone -> PC only, simplified)"
else
  # Full build: all modes including nearby, code, QR, cross-platform
  cp -r app/src/main/res "$BUILD/res"
  cp -r app/src/main/java "$BUILD/src"
  MANIFEST=app/src/main/AndroidManifest.xml
  KEYSTORE=keystore/linkctrl-release.jks
  KS_PASS="linkctrl2026"
  KEY_PASS="linkctrl2026"
  KEY_ALIAS=linkctrl
  OUT="$BUILD/Dropify.apk"
  echo "==> Mode: FULL (all sharing modes)"
fi

echo "==> Compile resources"
"$AAPT2" compile --dir "$BUILD/res" -o "$BUILD/res.zip"

echo "==> Link resources"
"$AAPT2" link -I "$ANDROID_JAR" \
  --manifest "$MANIFEST" \
  --java "$BUILD/gen" \
  -o "$BUILD/apk/base.apk" \
  "$BUILD/res.zip"

echo "==> Compile Java"
find "$BUILD/src" "$BUILD/gen" -name "*.java" > "$BUILD/sources.txt"
"$JAVAC" -source 1.8 -target 1.8 -classpath "$ANDROID_JAR" -d "$BUILD/classes" @"$BUILD/sources.txt"

echo "==> Dex"
find "$BUILD/classes" -name "*.class" > "$BUILD/classes.txt"
"$D8" --lib "$ANDROID_JAR" --output "$BUILD/apk" @"$BUILD/classes.txt"

echo "==> Package APK"
cd "$BUILD/apk"
cp base.apk Dropify-unaligned.apk
zip -q -u Dropify-unaligned.apk classes.dex
cd ../..

if [ -x "$ZIPALIGN" ]; then
  echo "==> Zipalign"
  "$ZIPALIGN" -f 4 "$BUILD/apk/Dropify-unaligned.apk" "$BUILD/apk/Dropify-unsigned.apk"
else
  cp "$BUILD/apk/Dropify-unaligned.apk" "$BUILD/apk/Dropify-unsigned.apk"
fi

echo "==> Sign"
SIGN_ARGS=(sign --ks "$KEYSTORE" --ks-pass "pass:$KS_PASS" --key-pass "pass:$KEY_PASS")
if [ -n "$KEY_ALIAS" ]; then SIGN_ARGS+=(--ks-key-alias "$KEY_ALIAS"); fi
"$APKSIGNER" "${SIGN_ARGS[@]}" --out "$OUT" "$BUILD/apk/Dropify-unsigned.apk"

echo "==> Done"
ls -lh "$OUT"