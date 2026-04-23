package io.kubemc.artifact.application.core;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.artifact.domain.core.ServerCoreArtifact;

@ApplicationScoped
public class ServerCoreArtifactService {
    public ServerCoreArtifact findById(String id) {
        return null;
    }

    public List<ServerCoreArtifact> findAll() {
        return List.of();
    }

    public ServerCoreArtifact create(String name, String version, String minecraftVersion, String downloadUrl,
            String sha256) {
        return null;
    }

    public void delete(String id) {
    }
}
