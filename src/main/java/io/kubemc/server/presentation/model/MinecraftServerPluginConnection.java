package io.kubemc.server.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftServerPluginConnection implements Connection {
    private final List<MinecraftServerPluginEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftServerPluginConnection(List<MinecraftServerPluginEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftServerPluginEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
