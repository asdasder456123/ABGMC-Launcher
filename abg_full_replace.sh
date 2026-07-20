#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABGMC Full Identity Modifier ==="

cd ~/ABGMC-Launcher || exit

echo "عمل نسخة احتياطية..."

cp -r app_pojavlauncher/src/main app_pojavlauncher/src/main_backup_abg 2>/dev/null

echo "تبديل الأسماء..."

grep -rl "PojavLauncher" app_pojavlauncher/src/main | while read file
do
    sed -i 's/PojavLauncher/ABGMC/g' "$file"
done

grep -rl "pojavlauncher" app_pojavlauncher/src/main | while read file
do
    sed -i 's/pojavlauncher/abgmc/g' "$file"
done

echo "✅ تم تنظيف الهوية بالكامل"
echo "النسخة الاحتياطية:"
echo "app_pojavlauncher/src/main_backup_abg"
