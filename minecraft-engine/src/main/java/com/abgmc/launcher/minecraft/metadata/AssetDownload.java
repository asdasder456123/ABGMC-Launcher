package com.abgmc.launcher.minecraft.metadata;

import java.net.URI;
import java.nio.file.Path;

public record AssetDownload(
        String hash,
        URI url,
        Path destination
) {}
