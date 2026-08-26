rootProject.name = "ABGMC-Launcher"

include(
    ":core",
    ":downloader",
    ":runtime",
    ":minecraft-engine",
    ":launcher-engine",
    ":launch-pipeline",
    ":native-engine",
    ":graphics:lwjgl",
    ":graphics:glfw",
    ":graphics:android-glfw"
)
