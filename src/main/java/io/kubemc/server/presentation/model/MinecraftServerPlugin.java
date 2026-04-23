package io.kubemc.server.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.server.domain.ServerPlugin;

public class MinecraftServerPlugin implements Node {
    private final String id;
    private final String name;

    public MinecraftServerPlugin(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static MinecraftServerPlugin from(ServerPlugin plugin) {
        if (plugin == null) {
            return null;
        }
        return new MinecraftServerPlugin(plugin.getId(), plugin.getName());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
