#!/data/data/com.termux/files/usr/bin/bash

echo "=== ABG NDK Termux Environment Fix ==="

export HOST_TAG=linux-x86_64
export NDK_HOST_TAG=linux-x86_64
export HOST_ARCH=x86_64
export HOST_OS=linux

export ANDROID_NDK_HOME=$HOME/android-sdk/ndk/25.2.9519653
export NDK_ROOT=$ANDROID_NDK_HOME

export PATH=$ANDROID_NDK_HOME:$PATH

echo "HOST_TAG=$HOST_TAG"
echo "NDK_HOST_TAG=$NDK_HOST_TAG"
echo "HOST_ARCH=$HOST_ARCH"

# اجبار ndk على x86_64
cat > "$ANDROID_NDK_HOME/source.properties" <<EOF
Pkg.Desc = Android NDK
Pkg.Revision = 25.2.9519653
EOF

echo "✅ Environment fixed"
