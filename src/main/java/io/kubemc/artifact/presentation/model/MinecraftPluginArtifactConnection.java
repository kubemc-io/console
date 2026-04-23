package io.kubemc.artifact.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftPluginArtifactConnection implements Connection {
    private final List<MinecraftPluginArtifactEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftPluginArtifactConnection(List<MinecraftPluginArtifactEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftPluginArtifactEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
