plugins {
    `java-library`
}

group = "com.abgmc.launcher"
version = "0.1.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.13.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.13.4")
}

val nativeDir = layout.buildDirectory.dir("native/arm64-v8a")

val buildNative by tasks.registering(Exec::class) {
    inputs.file("src/main/cpp/abgmc_native.cpp")
    outputs.file(nativeDir.map { it.file("libabgmc_native.so") })

    doFirst {
        nativeDir.get().asFile.mkdirs()
    }

    commandLine(
        "clang++",
        "--target=aarch64-linux-android24",
        "-std=c++17",
        "-fPIC",
        "-shared",
        "src/main/cpp/abgmc_native.cpp",
        "-llog",
        "-o",
        nativeDir.get().file("libabgmc_native.so").asFile.absolutePath
    )
}

tasks.test {
    dependsOn(buildNative)

    useJUnitPlatform()

    systemProperty(
        "java.library.path",
        nativeDir.get().asFile.absolutePath
    )

    environment(
        "LD_LIBRARY_PATH",
        nativeDir.get().asFile.absolutePath
    )
}

tasks.jar {
    archiveBaseName.set("abgmc-native-engine")

    dependsOn(buildNative)

    from(nativeDir) {
        into("native/arm64-v8a")
    }
}
