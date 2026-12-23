#!/usr/bin/env bash
set -euo pipefail
mkdir -p verification
package=dev.fl3xy.wallhue
apk=app/build/outputs/apk/release/app-release.apk
component="$package/.MainActivity"

adb install "$apk" | tee verification/smoke-install.txt
grep -q 'Success' verification/smoke-install.txt
adb shell dumpsys package "$package" > verification/smoke-package.txt
grep -q 'versionCode=3' verification/smoke-package.txt
grep -q 'versionName=1.0.2' verification/smoke-package.txt

launch_and_verify() {
    local phase=$1
    adb shell am start -W -n "$component" | tee "verification/smoke-$phase-launch.txt"
    grep -q 'Status: ok' "verification/smoke-$phase-launch.txt"
    sleep 3
    adb shell pidof "$package" | grep -E '[0-9]+'
    adb shell dumpsys activity activities > "verification/smoke-$phase-activity.txt"
    grep -E '(mResumedActivity|topResumedActivity).*dev.fl3xy.wallhue' "verification/smoke-$phase-activity.txt"
    adb exec-out screencap -p > "verification/smoke-$phase.png"
    test -s "verification/smoke-$phase.png"
}

launch_and_verify fresh
adb shell pm grant "$package" android.permission.WRITE_SECURE_SETTINGS
adb shell dumpsys package "$package" > verification/smoke-permission.txt
grep -F 'android.permission.WRITE_SECURE_SETTINGS: granted=true' verification/smoke-permission.txt
adb shell am force-stop "$package"
launch_and_verify setup
echo 'Fresh installation, version, foreground launch, permission grant and relaunch passed on Android 14.' | tee verification/smoke-success.txt
