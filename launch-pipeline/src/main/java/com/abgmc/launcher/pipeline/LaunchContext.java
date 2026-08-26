package com.abgmc.launcher.pipeline;

import com.abgmc.launcher.engine.LaunchRequest;
import com.abgmc.launcher.engine.LaunchCommand;

public final class LaunchContext {

    private final LaunchRequest request;

    private LaunchStage stage = LaunchStage.CREATED;
    private LaunchCommand command;
    private Process process;
    private Throwable failure;

    public LaunchContext(LaunchRequest request) {
        this.request = request;
    }

    public LaunchRequest request() {
        return request;
    }

    public LaunchStage stage() {
        return stage;
    }

    public void stage(LaunchStage stage) {
        this.stage = stage;
    }

    public LaunchCommand command() {
        return command;
    }

    public void command(LaunchCommand command) {
        this.command = command;
    }

    public Process process() {
        return process;
    }

    public void process(Process process) {
        this.process = process;
    }

    public Throwable failure() {
        return failure;
    }

    public void failure(Throwable failure) {
        this.failure = failure;
    }
}
