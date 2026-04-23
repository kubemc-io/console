package io.kubemc.server.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftServerModConnection implements Connection {
    private final List<MinecraftServerModEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftServerModConnection(List<MinecraftServerModEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftServerModEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
