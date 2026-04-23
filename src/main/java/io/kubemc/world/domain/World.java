package io.kubemc.world.domain;

public class World {
    private String id;
    private String name;

    public World() {
    }

    public World(String id, String name) {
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
