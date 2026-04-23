package io.kubemc.artifact.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftResourcePackArtifactEdge implements Edge {
    private final String cursor;
    private final MinecraftResourcePackArtifact node;

    public MinecraftResourcePackArtifactEdge(String cursor, MinecraftResourcePackArtifact node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftResourcePackArtifact getNode() {
        return node;
    }
}
