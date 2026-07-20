#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG Gradle Properties Fix ==="

cp gradle.properties gradle.properties.backup_abg

cat > gradle.properties <<'EOF'
org.gradle.configureondemand=true

android.useAndroidX=true
android.bundle.language.enableSplit=false

org.gradle.jvmargs=-Xmx4096M

android.nonTransitiveRClass=false
android.nonFinalResIds=false

android.aapt2FromMavenOverride=/data/data/com.termux/files/usr/bin/aapt2

org.gradle.java.installations.auto-detect=true
org.gradle.java.installations.paths=/data/data/com.termux/files/usr/lib/jvm/java-17-openjdk,/data/data/com.termux/files/usr/lib/jvm/java-21-openjdk
EOF

echo "✅ تم إصلاح gradle.properties"
echo "Backup: gradle.properties.backup_abg"
