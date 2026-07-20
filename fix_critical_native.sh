#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG CriticalNative Fix ==="

FILE="app_pojavlauncher/src/main/java/dalvik/annotation/optimization/CriticalNative.java"

if [ -f "$FILE" ]; then
    mv "$FILE" "$FILE.backup_abg"
    echo "✅ تم تعطيل CriticalNative.java"
else
    echo "⚠️ الملف غير موجود"
fi

echo "جاهز للبناء"
