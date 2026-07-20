#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG Build Fix Modifier ==="

FILE="app_pojavlauncher/build.gradle"

if [ ! -f "$FILE" ]; then
    echo "❌ الملف غير موجود"
    exit 1
fi

cp "$FILE" "$FILE.backup_abg"

echo "✅ تم عمل نسخة احتياطية"

# إصلاح إعدادات Java 8 toolchain
sed -i "s/sourceCompatibility JavaVersion.VERSION_1_8/sourceCompatibility JavaVersion.VERSION_17/g" "$FILE"
sed -i "s/targetCompatibility JavaVersion.VERSION_1_8/targetCompatibility JavaVersion.VERSION_17/g" "$FILE"

# تعطيل المشاكل القديمة
sed -i "/buildToolsVersion/c\    buildToolsVersion = '35.0.0'" "$FILE"

echo "✅ تم تعديل Java و Build Tools"

echo "النسخة الاحتياطية:"
echo "$FILE.backup_abg"
