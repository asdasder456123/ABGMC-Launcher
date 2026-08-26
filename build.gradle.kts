plugins {
    `java-library`
}

allprojects {
    group = "com.abgmc"
    version = "0.1.0"
}

subprojects {
    apply(plugin = "java-library")

    repositories {
        mavenCentral()
    }

    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }
}

project(":core") {
    dependencies {
        testImplementation("org.junit.jupiter:junit-jupiter:5.13.4")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.13.4")
    }
}

project(":minecraft-engine") {
    dependencies {
        api(project(":core"))
        api(project(":downloader"))
        implementation("com.fasterxml.jackson.core:jackson-databind:2.20.0")
    }
}

project(":launcher-engine") {
    dependencies {
        api(project(":core"))
        api(project(":runtime"))
        api(project(":minecraft-engine"))
    }
}

project(":launch-pipeline") {
    dependencies {
        api(project(":launcher-engine"))
        api(project(":native-engine"))
    }
}

project(":runtime") {
    dependencies {
        api(project(":core"))
    }
}

project(":native-engine") {
    dependencies {
        api(project(":runtime"))
    }
}

project(":graphics:lwjgl") {
    dependencies {
        api(project(":native-engine"))
    }
}

project(":graphics:glfw") {
}

project(":graphics:android-glfw") {
    dependencies {
        api(project(":graphics:glfw"))
    }
}
