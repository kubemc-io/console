package io.kubemc.proxy.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftProxyPluginConnection implements Connection {
    private final List<MinecraftProxyPluginEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftProxyPluginConnection(List<MinecraftProxyPluginEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftProxyPluginEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
