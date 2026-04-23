package io.kubemc.server.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftServerPluginEdge implements Edge {
    private final String cursor;
    private final MinecraftServerPlugin node;

    public MinecraftServerPluginEdge(String cursor, MinecraftServerPlugin node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftServerPlugin getNode() {
        return node;
    }
}
