package io.kubemc.server.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.server.domain.ServerPlugin;

@ApplicationScoped
public class ServerPluginService {
    public ServerPlugin findById(String id) {
        return null;
    }

    public List<ServerPlugin> findAll() {
        return List.of();
    }

    public ServerPlugin create(String name) {
        return null;
    }

    public void delete(String id) {
    }
}
