package com.abgmc.launcher.engine;

import com.abgmc.launcher.core.LaunchProfile;
import com.abgmc.launcher.runtime.JavaRuntime;

import java.util.Objects;

public record LaunchRequest(
        LaunchProfile profile,
        JavaRuntime runtime
) {
    public LaunchRequest {
        Objects.requireNonNull(profile, "profile");
        Objects.requireNonNull(runtime, "runtime");
    }
}
