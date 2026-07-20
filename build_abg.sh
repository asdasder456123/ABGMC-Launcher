#!/data/data/com.termux/files/usr/bin/bash

cd ~/ABGMC-Launcher

export HOST_TAG=linux-aarch64
export NDK_HOST=linux-aarch64
export NDK_HOST_ARCH=aarch64

./gradlew clean
./gradlew :app_pojavlauncher:assembleDebug
