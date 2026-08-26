package com.abgmc.launcher.pipeline;

public enum LaunchStage {

    CREATED,
    VALIDATING,
    PREPARING,
    NATIVE_INITIALIZING,
    JVM_INITIALIZING,
    MINECRAFT_STARTING,
    RUNNING,
    FAILED,
    FINISHED
}
