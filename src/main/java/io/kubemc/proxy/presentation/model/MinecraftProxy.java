package io.kubemc.proxy.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.proxy.domain.Proxy;

public class MinecraftProxy implements Node {
    private final String id;
    private final String name;

    public MinecraftProxy(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static MinecraftProxy from(Proxy proxy) {
        if (proxy == null) {
            return null;
        }
        return new MinecraftProxy(proxy.getId(), proxy.getName());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
