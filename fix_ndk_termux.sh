#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG NDK Termux ARM64 Fix ==="

export HOST_TAG=linux-x86_64
export NDK_HOST_TAG=linux-x86_64

sed -i '/HOST_TAG/d' app_pojavlauncher/src/main/jni/Application.mk 2>/dev/null

echo "APP_HOST_TAG := linux-x86_64" >> app_pojavlauncher/src/main/jni/Application.mk

echo "✅ NDK host fixed"
