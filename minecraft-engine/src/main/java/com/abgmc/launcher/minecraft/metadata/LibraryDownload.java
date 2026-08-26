package com.abgmc.launcher.minecraft.metadata;

import java.net.URI;
import java.nio.file.Path;

public record LibraryDownload(
        String name,
        URI url,
        Path destination,
        String sha1
) {}
