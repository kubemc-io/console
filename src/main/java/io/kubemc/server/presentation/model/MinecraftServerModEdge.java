package io.kubemc.server.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftServerModEdge implements Edge {
    private final String cursor;
    private final MinecraftServerMod node;

    public MinecraftServerModEdge(String cursor, MinecraftServerMod node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftServerMod getNode() {
        return node;
    }
}
