package io.kubemc.artifact.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftModArtifactConnection implements Connection {
    private final List<MinecraftModArtifactEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftModArtifactConnection(List<MinecraftModArtifactEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftModArtifactEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
