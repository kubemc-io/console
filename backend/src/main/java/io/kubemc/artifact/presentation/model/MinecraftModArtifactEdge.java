package io.kubemc.artifact.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class MinecraftModArtifactEdge implements Edge {
    private final String cursor;
    private final MinecraftModArtifact node;

    public MinecraftModArtifactEdge(String cursor, MinecraftModArtifact node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public MinecraftModArtifact getNode() {
        return node;
    }
}
