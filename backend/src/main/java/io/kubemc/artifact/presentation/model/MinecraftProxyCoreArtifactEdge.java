package io.kubemc.artifact.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftProxyCoreArtifactEdge implements Edge {
    private final String cursor;
    private final MinecraftProxyCoreArtifact node;

    public MinecraftProxyCoreArtifactEdge(String cursor, MinecraftProxyCoreArtifact node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftProxyCoreArtifact getNode() {
        return node;
    }
}
