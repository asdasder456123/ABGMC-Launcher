#!/data/data/com.termux/files/usr/bin/bash

FILE="app_pojavlauncher/src/main/java/net/kdt/pojavlaunch/Tools.java"

echo "ABGMC Java Name Modifier ==="

cp "$FILE" "$FILE.backup_auto"

sed -i 's/PojavLauncher/ABGMC Launcher/g' "$FILE"

echo "✅ تم تعديل اسم اللانشر داخل Java"
