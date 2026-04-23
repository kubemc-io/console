package io.kubemc.world.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.world.domain.World;

public class MinecraftWorld implements Node {
    private final String id;
    private final String name;

    public MinecraftWorld(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static MinecraftWorld from(World world) {
        if (world == null) {
            return null;
        }
        return new MinecraftWorld(world.getId(), world.getName());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
