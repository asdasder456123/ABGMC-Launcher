package com.abgmc.launcher.nativeengine.linker;

import java.nio.file.Path;
import java.util.List;

public interface LinkerHook {

    void initialize(List<Path> nativeDirectories);

    Path resolve(String libraryName);

    boolean exists(String libraryName);
}
