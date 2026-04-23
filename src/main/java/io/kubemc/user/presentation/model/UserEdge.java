package io.kubemc.user.presentation.model;

import io.kubemc.common.presentation.graphql.Edge;

public class UserEdge implements Edge {
    private final String cursor;
    private final User node;

    public UserEdge(String cursor, User node) {
        this.cursor = cursor;
        this.node = node;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public User getNode() {
        return node;
    }
}
