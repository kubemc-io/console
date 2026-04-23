package io.kubemc.world.presentation.model;

import java.util.List;

import io.kubemc.common.presentation.graphql.Connection;
import io.kubemc.common.presentation.graphql.PageInfo;

public class MinecraftWorldConnection implements Connection {
    private final List<MinecraftWorldEdge> edges;
    private final PageInfo pageInfo;

    public MinecraftWorldConnection(List<MinecraftWorldEdge> edges, PageInfo pageInfo) {
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @Override
    public List<MinecraftWorldEdge> getEdges() {
        return edges;
    }

    @Override
    public PageInfo getPageInfo() {
        return pageInfo;
    }
}
