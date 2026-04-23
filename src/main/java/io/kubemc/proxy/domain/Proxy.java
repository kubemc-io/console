package io.kubemc.proxy.domain;

public class Proxy {
    private String id;
    private String name;

    public Proxy() {
    }

    public Proxy(String id, String name) {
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
