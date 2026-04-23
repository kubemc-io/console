package io.kubemc.common.presentation.graphql;

public interface Edge {
    String getCursor();

    Node getNode();
}
