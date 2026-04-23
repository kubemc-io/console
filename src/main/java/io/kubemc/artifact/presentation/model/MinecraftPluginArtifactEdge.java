package io.kubemc.artifact.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftPluginArtifactEdge implements Edge {
    private final String cursor;
    private final MinecraftPluginArtifact node;

    public MinecraftPluginArtifactEdge(String cursor, MinecraftPluginArtifact node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftPluginArtifact getNode() {
        return node;
    }
}
