package io.kubemc.server.domain;

public class ServerMod {
    private String id;
    private String name;

    public ServerMod() {
    }

    public ServerMod(String id, String name) {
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
