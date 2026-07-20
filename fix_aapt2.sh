#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG AAPT2 Fix ==="

echo "android.aapt2FromMavenOverride=/data/data/com.termux/files/usr/bin/aapt2" >> gradle.properties

echo "✅ تم إضافة مسار AAPT2 الخاص بـ Termux"
