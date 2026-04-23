package io.kubemc.proxy.domain;

public class ProxyPlugin {
    private String id;
    private String name;

    public ProxyPlugin() {
    }

    public ProxyPlugin(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
