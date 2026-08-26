package com.abgmc.launcher.minecraft.loader;

import com.abgmc.launcher.minecraft.MinecraftLibrary;
import com.abgmc.launcher.minecraft.MinecraftMetadata;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class MinecraftMetadataLoader {

    private final ObjectMapper mapper;

    public MinecraftMetadataLoader() {
        this.mapper = new ObjectMapper();
    }

    public MinecraftMetadata load(Path versionJson) throws IOException {
        Objects.requireNonNull(versionJson, "versionJson");

        if (!Files.isRegularFile(versionJson)) {
            throw new IOException(
                    "Minecraft version JSON does not exist: " + versionJson
            );
        }

        JsonNode root = mapper.readTree(versionJson.toFile());

        String id = text(root, "id");
        String type = text(root, "type");
        String mainClass = text(root, "mainClass");

        String assetIndex = null;

        JsonNode assets = root.get("assets");
        if (assets != null && assets.isTextual()) {
            assetIndex = assets.asText();
        }

        List<MinecraftLibrary> libraries = new ArrayList<>();

        JsonNode librariesNode = root.get("libraries");

        if (librariesNode != null && librariesNode.isArray()) {
            for (JsonNode library : librariesNode) {
                MinecraftLibrary parsed = parseLibrary(library);

                if (parsed != null) {
                    libraries.add(parsed);
                }
            }
        }

        return new MinecraftMetadata(
                id,
                type,
                mainClass,
                assetIndex,
                libraries
        );
    }

    private MinecraftLibrary parseLibrary(JsonNode node) {

        JsonNode downloads = node.get("downloads");
        JsonNode artifact = downloads == null
                ? null
                : downloads.get("artifact");

        if (artifact == null) {
            return null;
        }

        String name = text(node, "name");
        String path = text(artifact, "path");
        String url = text(artifact, "url");

        String sha1 = artifact.has("sha1")
                ? artifact.get("sha1").asText()
                : "";

        long size = artifact.has("size")
                ? artifact.get("size").asLong()
                : 0L;

        List<String> allowedOs = new ArrayList<>();

        JsonNode rules = node.get("rules");

        if (rules != null && rules.isArray()) {
            for (JsonNode rule : rules) {
                JsonNode os = rule.get("os");

                if (os != null && os.has("name")) {
                    allowedOs.add(os.get("name").asText());
                }
            }
        }

        return new MinecraftLibrary(
                name,
                path,
                url,
                sha1,
                size,
                allowedOs
        );
    }

    private String text(JsonNode node, String field) {
        JsonNode value = node.get(field);

        if (value == null || !value.isTextual()) {
            throw new IllegalArgumentException(
                    "Missing Minecraft metadata field: " + field
            );
        }

        return value.asText();
    }
}
