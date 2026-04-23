package io.kubemc.server.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftServerEdge implements Edge {
    private final String cursor;
    private final MinecraftServer node;

    public MinecraftServerEdge(String cursor, MinecraftServer node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftServer getNode() {
        return node;
    }
}
