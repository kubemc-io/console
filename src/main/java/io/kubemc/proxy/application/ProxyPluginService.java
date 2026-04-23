package io.kubemc.proxy.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.proxy.domain.ProxyPlugin;

@ApplicationScoped
public class ProxyPluginService {
    public ProxyPlugin findById(String id) {
        return null;
    }

    public List<ProxyPlugin> findAll() {
        return List.of();
    }

    public ProxyPlugin create(String name) {
        return null;
    }

    public void delete(String id) {
    }
}
