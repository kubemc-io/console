package io.kubemc.world.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.world.domain.World;

@ApplicationScoped
public class WorldService {
    public World findById(String id) {
        return null;
    }

    public List<World> findAll() {
        return List.of();
    }

    public World create(String name) {
        return null;
    }

    public void delete(String id) {
    }
}
