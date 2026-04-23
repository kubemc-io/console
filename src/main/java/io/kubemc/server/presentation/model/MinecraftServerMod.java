package io.kubemc.server.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.server.domain.ServerMod;

public class MinecraftServerMod implements Node {
    private final String id;
    private final String name;

    public MinecraftServerMod(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static MinecraftServerMod from(ServerMod mod) {
        if (mod == null) {
            return null;
        }
        return new MinecraftServerMod(mod.getId(), mod.getName());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
