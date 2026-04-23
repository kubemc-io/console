package io.kubemc.artifact.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftResourcePackArtifactConnection implements Connection {
    private final List<MinecraftResourcePackArtifactEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftResourcePackArtifactConnection(List<MinecraftResourcePackArtifactEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftResourcePackArtifactEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
