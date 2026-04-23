package io.kubemc.world.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftWorldEdge implements Edge {
    private final String cursor;
    private final MinecraftWorld node;

    public MinecraftWorldEdge(String cursor, MinecraftWorld node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftWorld getNode() {
        return node;
    }
}
