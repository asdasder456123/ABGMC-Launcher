#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG Java 8 Compatibility Fix ==="

FILE="app_pojavlauncher/build.gradle"

if [ ! -f "$FILE" ]; then
    echo "❌ الملف غير موجود"
    exit 1
fi

cp "$FILE" "$FILE.backup_java8"

echo "✅ نسخة احتياطية اتعملت"

# رجوع compileOptions إلى Java 8
sed -i 's/sourceCompatibility JavaVersion.VERSION_17/sourceCompatibility JavaVersion.VERSION_1_8/g' "$FILE"
sed -i 's/targetCompatibility JavaVersion.VERSION_17/targetCompatibility JavaVersion.VERSION_1_8/g' "$FILE"

# إضافة إعداد javac لو مش موجود
if ! grep -q "options.compilerArgs" "$FILE"; then
cat >> "$FILE" <<'EOF'

tasks.withType(JavaCompile).configureEach {
    options.compilerArgs += ["--release", "8"]
}
EOF
fi

echo "✅ تم إصلاح إعدادات Java 8"
echo "Backup: $FILE.backup_java8"
