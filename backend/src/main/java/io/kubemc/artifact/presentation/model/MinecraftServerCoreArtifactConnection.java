package io.kubemc.artifact.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftServerCoreArtifactConnection implements Connection {
    private final List<MinecraftServerCoreArtifactEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftServerCoreArtifactConnection(List<MinecraftServerCoreArtifactEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftServerCoreArtifactEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
