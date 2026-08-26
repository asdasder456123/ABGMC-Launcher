package com.abgmc.launcher.minecraft.metadata;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class VersionMetadataLoader {

    private final ObjectMapper mapper = new ObjectMapper();

    public MinecraftVersion load(Path metadataFile) throws IOException {
        Objects.requireNonNull(metadataFile, "metadataFile");

        if (!Files.isRegularFile(metadataFile)) {
            throw new IOException(
                    "Minecraft metadata file not found: " + metadataFile
            );
        }

        JsonNode root = mapper.readTree(metadataFile.toFile());

        String id = requiredText(root, "id");
        String mainClass = requiredText(root, "mainClass");

        String clientJar = "";
        JsonNode downloads = root.path("downloads");
        JsonNode client = downloads.path("client");

        if (client.has("url")) {
            clientJar = client.path("url").asText();
        }

        List<String> libraries = new ArrayList<>();
        JsonNode librariesNode = root.path("libraries");

        if (librariesNode.isArray()) {
            for (JsonNode library : librariesNode) {
                JsonNode artifact = library.path("downloads").path("artifact");

                if (artifact.has("url")) {
                    libraries.add(artifact.path("url").asText());
                }
            }
        }

        List<String> gameArguments = readArguments(root.path("arguments").path("game"));
        List<String> jvmArguments = readArguments(root.path("arguments").path("jvm"));

        return new MinecraftVersion(
                id,
                mainClass,
                clientJar,
                libraries,
                gameArguments,
                jvmArguments
        );
    }

    private List<String> readArguments(JsonNode node) {
        List<String> result = new ArrayList<>();

        if (!node.isArray()) {
            return result;
        }

        for (JsonNode entry : node) {
            if (entry.isTextual()) {
                result.add(entry.asText());
            } else if (entry.isObject()) {
                JsonNode value = entry.get("value");

                if (value == null) {
                    continue;
                }

                if (value.isTextual()) {
                    result.add(value.asText());
                } else if (value.isArray()) {
                    for (JsonNode item : value) {
                        if (item.isTextual()) {
                            result.add(item.asText());
                        }
                    }
                }
            }
        }

        return result;
    }

    private String requiredText(JsonNode root, String field) {
        JsonNode value = root.get(field);

        if (value == null || !value.isTextual() || value.asText().isBlank()) {
            throw new IllegalArgumentException(
                    "Missing Minecraft metadata field: " + field
            );
        }

        return value.asText();
    }
}
