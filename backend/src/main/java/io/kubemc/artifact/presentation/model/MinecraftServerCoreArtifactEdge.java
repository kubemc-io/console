package io.kubemc.artifact.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftServerCoreArtifactEdge implements Edge {
    private final String cursor;
    private final MinecraftServerCoreArtifact node;

    public MinecraftServerCoreArtifactEdge(String cursor, MinecraftServerCoreArtifact node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftServerCoreArtifact getNode() {
        return node;
    }
}
