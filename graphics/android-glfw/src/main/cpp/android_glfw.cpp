#include <jni.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_abgmc_launcher_graphics_android_AndroidGlfw_nativeBackend(
        JNIEnv* env,
        jclass
) {
    return env->NewStringUTF("android-glfw");
}

extern "C"
JNIEXPORT jboolean JNICALL
Java_com_abgmc_launcher_graphics_android_AndroidGlfw_nativeAvailable(
        JNIEnv*,
        jclass
) {
    return JNI_TRUE;
}
