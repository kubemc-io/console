package io.kubemc.proxy.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftProxyConnection implements Connection {
    private final List<MinecraftProxyEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftProxyConnection(List<MinecraftProxyEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftProxyEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
