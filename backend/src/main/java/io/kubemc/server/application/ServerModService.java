package io.kubemc.server.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.server.domain.ServerMod;

@ApplicationScoped
public class ServerModService {
    public ServerMod findById(String id) {
        return null;
    }

    public List<ServerMod> findAll() {
        return List.of();
    }

    public ServerMod create(String name) {
        return null;
    }

    public void delete(String id) {
    }
}
