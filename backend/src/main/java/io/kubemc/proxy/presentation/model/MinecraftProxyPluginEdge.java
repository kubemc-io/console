package io.kubemc.proxy.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftProxyPluginEdge implements Edge {
    private final String cursor;
    private final MinecraftProxyPlugin node;

    public MinecraftProxyPluginEdge(String cursor, MinecraftProxyPlugin node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftProxyPlugin getNode() {
        return node;
    }
}
