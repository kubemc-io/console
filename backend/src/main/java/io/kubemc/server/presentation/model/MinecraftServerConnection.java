package io.kubemc.server.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftServerConnection implements Connection {
    private final List<MinecraftServerEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftServerConnection(List<MinecraftServerEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftServerEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
