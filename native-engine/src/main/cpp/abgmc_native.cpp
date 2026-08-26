#include "abgmc_native.h"

#include <jni.h>

int abgmc_native_init() {
    return 1;
}

const char* abgmc_native_version() {
    return "ABGMC Native 0.1.0";
}

extern "C"
JNIEXPORT jint JNICALL
Java_com_abgmc_launcher_nativeengine_NativeRuntime_init(
        JNIEnv*,
        jclass) {
    return abgmc_native_init();
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_abgmc_launcher_nativeengine_NativeRuntime_version(
        JNIEnv* env,
        jclass) {
    return env->NewStringUTF(abgmc_native_version());
}
