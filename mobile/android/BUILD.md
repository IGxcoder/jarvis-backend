# Jarvis Android Build Instructions
# Prerequisites: Java JDK 17, Android SDK (ANDROID_HOME set)

# 1. Accept SDK licenses
$env:ANDROID_HOME\cmdline-tools\latest\bin\sdkmanager.bat --licenses

# 2. Install needed platforms
$env:ANDROID_HOME\cmdline-tools\latest\bin\sdkmanager.bat "platform-tools" "platforms;android-34" "build-tools;34.0.0"

# 3. Build APK
cd C:\jarvis-assistant\mobile\android
gradlew.bat assembleDebug

# 4. Install on device
adb install app\build\outputs\apk\debug\app-debug.apk
