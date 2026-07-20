#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABGMC Launcher Modifier ==="

PROJECT="$HOME/ABGMC-Launcher"
FILE="$PROJECT/app_pojavlauncher/src/main/res/values/strings.xml"

if [ ! -f "$FILE" ]; then
    echo "❌ الملف غير موجود"
    exit 1
fi

echo "عمل نسخة احتياطية..."
cp "$FILE" "$FILE.backup"

echo "تعديل اسم التطبيق..."

sed -i 's#PojavLauncher (Minecraft: Java Edition for Android)#ABGMC Launcher#g' "$FILE"

sed -i 's#<string name="app_short_name">PojavLauncher</string>#<string name="app_short_name">ABGMC</string>#g' "$FILE"

echo "✅ تم تعديل الهوية بنجاح"
echo "النسخة الاحتياطية موجودة هنا:"
echo "$FILE.backup"
