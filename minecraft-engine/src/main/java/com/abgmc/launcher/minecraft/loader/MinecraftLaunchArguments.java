package com.abgmc.launcher.minecraft.loader;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class MinecraftLaunchArguments {

    public List<String> resolve(
            JsonNode argumentsNode,
            String minecraftVersion,
            String gameDirectory,
            String assetsDirectory,
            String assetIndex,
            String uuid,
            String username,
            String accessToken
    ) {
        Objects.requireNonNull(argumentsNode, "argumentsNode");

        List<String> result = new ArrayList<>();

        JsonNode game = argumentsNode.get("game");

        if (game != null && game.isArray()) {
            for (JsonNode argument : game) {
                appendArgument(
                        result,
                        argument,
                        minecraftVersion,
                        gameDirectory,
                        assetsDirectory,
                        assetIndex,
                        uuid,
                        username,
                        accessToken
                );
            }
        }

        return List.copyOf(result);
    }

    private void appendArgument(
            List<String> result,
            JsonNode node,
            String minecraftVersion,
            String gameDirectory,
            String assetsDirectory,
            String assetIndex,
            String uuid,
            String username,
            String accessToken
    ) {
        if (node.isTextual()) {
            result.add(replace(
                    node.asText(),
                    minecraftVersion,
                    gameDirectory,
                    assetsDirectory,
                    assetIndex,
                    uuid,
                    username,
                    accessToken
            ));
            return;
        }

        if (!node.isObject()) {
            return;
        }

        // Conditional arguments will be handled by the
        // rule resolver once authentication/platform data
        // is connected.
        JsonNode value = node.get("value");

        if (value == null) {
            return;
        }

        if (value.isTextual()) {
            result.add(replace(
                    value.asText(),
                    minecraftVersion,
                    gameDirectory,
                    assetsDirectory,
                    assetIndex,
                    uuid,
                    username,
                    accessToken
            ));
            return;
        }

        if (value.isArray()) {
            for (JsonNode item : value) {
                if (item.isTextual()) {
                    result.add(replace(
                            item.asText(),
                            minecraftVersion,
                            gameDirectory,
                            assetsDirectory,
                            assetIndex,
                            uuid,
                            username,
                            accessToken
                    ));
                }
            }
        }
    }

    private String replace(
            String value,
            String minecraftVersion,
            String gameDirectory,
            String assetsDirectory,
            String assetIndex,
            String uuid,
            String username,
            String accessToken
    ) {
        return value
                .replace("${version}", minecraftVersion)
                .replace("${game_directory}", gameDirectory)
                .replace("${assets_root}", assetsDirectory)
                .replace("${assets_index_name}", assetIndex == null ? "" : assetIndex)
                .replace("${auth_uuid}", uuid == null ? "" : uuid)
                .replace("${auth_player_name}", username == null ? "" : username)
                .replace("${auth_access_token}", accessToken == null ? "" : accessToken)
                .replace("${user_type}", "msa");
    }
}
