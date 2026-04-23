package io.kubemc.server.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.server.domain.Server;

public class MinecraftServer implements Node {
    private final String id;
    private final String name;

    public MinecraftServer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static MinecraftServer from(Server server) {
        if (server == null) {
            return null;
        }
        return new MinecraftServer(server.getId(), server.getName());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
