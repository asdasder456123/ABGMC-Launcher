# ABGMC Native Build

Target:

- Android ARM64
- ABI: arm64-v8a
- Minimum API: 24
- NDK: 27.0.12077973
- CMake: 4.x

Main native library:

libabgmc_native.so

The native layer is intentionally separated from the Java launcher
so future Pojav-style execution, linker hooks, JVM hooks, AWT,
Vulkan and LWJGL native components can be integrated independently.
