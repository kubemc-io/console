package io.kubemc.common.presentation.graphql;

import java.util.List;

public interface Connection {
    List<? extends Edge> getEdges();

    PageInfo getPageInfo();
}
