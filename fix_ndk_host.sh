#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG NDK Host Fix ==="

NDK="$HOME/android-sdk/ndk/25.2.9519653"

mkdir -p "$NDK/build/core"

echo "HOST_ARCH := x86_64" > "$NDK/build/core/abg_host_fix.mk"

sed -i '1i include $(NDK_ROOT)/build/core/abg_host_fix.mk' "$NDK/build/core/init.mk"

export HOST_ARCH=x86_64
export HOST_OS=linux

echo "✅ Host architecture patched"
