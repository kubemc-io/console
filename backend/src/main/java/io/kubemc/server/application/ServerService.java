package io.kubemc.server.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.server.domain.Server;

@ApplicationScoped
public class ServerService {
    public Server findById(String id) {
        return null;
    }

    public List<Server> findAll() {
        return List.of();
    }

    public Server create(String name) {
        return null;
    }

    public void delete(String id) {
    }
}
