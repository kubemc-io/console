package io.kubemc.proxy.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.proxy.domain.ProxyPlugin;

public class MinecraftProxyPlugin implements Node {
    private final String id;
    private final String name;

    public MinecraftProxyPlugin(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public static MinecraftProxyPlugin from(ProxyPlugin plugin) {
        if (plugin == null) {
            return null;
        }
        return new MinecraftProxyPlugin(plugin.getId(), plugin.getName());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
