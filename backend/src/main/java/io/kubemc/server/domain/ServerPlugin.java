package io.kubemc.server.domain;

public class ServerPlugin {
    private String id;
    private String name;

    public ServerPlugin() {
    }

    public ServerPlugin(String id, String name) {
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
