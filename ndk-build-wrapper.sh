#!/data/data/com.termux/files/usr/bin/bash

export HOST_TAG=linux-x86_64
export NDK_HOST_TAG=linux-x86_64
export NDK_ROOT=$HOME/android-sdk/ndk/25.2.9519653

export PATH=$PREFIX/bin:$PATH

exec $NDK_ROOT/ndk-build "$@"
