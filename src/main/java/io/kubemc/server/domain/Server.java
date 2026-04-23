package io.kubemc.server.domain;

public class Server {
    private String id;
    private String name;

    public Server() {
    }

    public Server(String id, String name) {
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
