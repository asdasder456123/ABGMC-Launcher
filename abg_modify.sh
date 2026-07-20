#!/data/data/com.termux/files/usr/bin/bash

FILE="app_pojavlauncher/src/main/res/values/strings.xml"

echo "ABGMC Launcher Modifier ==="

if [ ! -f "$FILE" ]; then
    echo "❌ الملف غير موجود"
    exit 1
fi

echo "عمل نسخة احتياطية..."
cp "$FILE" "$FILE.backup_auto"

echo "تعديل اسم التطبيق..."

sed -i 's#<string name="app_name">.*</string>#<string name="app_name">ABGMC Launcher</string>#' "$FILE"
sed -i 's#<string name="app_short_name">.*</string>#<string name="app_short_name">ABGMC</string>#' "$FILE"

echo "✅ تم تعديل الهوية بنجاح"
echo "النسخة الاحتياطية:"
echo "$FILE.backup_auto"
