package io.kubemc.artifact.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftProxyCoreArtifactConnection implements Connection {
    private final List<MinecraftProxyCoreArtifactEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftProxyCoreArtifactConnection(List<MinecraftProxyCoreArtifactEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftProxyCoreArtifactEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
