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
    api(project(":graphics:glfw"))
}

tasks.jar {
    archiveBaseName.set("abgmc-android-glfw")
}
