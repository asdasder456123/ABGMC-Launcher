#!/data/data/com.termux/files/usr/bin/bash

echo "ABGMC Game Path Modifier ==="

FILE="app_pojavlauncher/src/main/java/net/kdt/pojavlaunch/Tools.java"

sed -i 's#games/PojavLauncher#games/ABGMC#g' "$FILE"

echo "✅ تم تغيير مسار مجلد اللعبة إلى ABGMC"
