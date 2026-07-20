#!/data/data/com.termux/files/usr/bin/bash

echo "ABGMC Cleanup Modifier ==="

sed -i 's/PojavLauncher crash report/ABGMC Launcher crash report/g' app_pojavlauncher/src/main/java/net/kdt/pojavlaunch/PojavApplication.java

sed -i 's/PojavLauncher version/ABGMC Launcher version/g' app_pojavlauncher/src/main/res/layout/item_simple_list_1.xml

sed -i 's/PojavLauncher/ABGMC Launcher/g' app_pojavlauncher/src/main/assets/about_en.txt

echo "✅ تم تنظيف الهوية الأساسية"
