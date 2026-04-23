package io.kubemc.proxy.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftProxyEdge implements Edge {
    private final String cursor;
    private final MinecraftProxy node;

    public MinecraftProxyEdge(String cursor, MinecraftProxy node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftProxy getNode() {
        return node;
    }
}
