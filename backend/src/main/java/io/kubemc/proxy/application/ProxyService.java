package io.kubemc.proxy.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.proxy.domain.Proxy;

@ApplicationScoped
public class ProxyService {
    public Proxy findById(String id) {
        return null;
    }

    public List<Proxy> findAll() {
        return List.of();
    }

    public Proxy create(String name) {
        return null;
    }

    public void delete(String id) {
    }
}
