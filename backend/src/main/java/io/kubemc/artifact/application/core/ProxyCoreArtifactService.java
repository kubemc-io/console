package io.kubemc.artifact.application.core;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.artifact.domain.core.ProxyCoreArtifact;

@ApplicationScoped
public class ProxyCoreArtifactService {
    public ProxyCoreArtifact findById(String id) {
        return null;
    }

    public List<ProxyCoreArtifact> findAll() {
        return List.of();
    }

    public ProxyCoreArtifact create(String name, String version, String minecraftVersion, String downloadUrl,
            String sha256) {
        return null;
    }

    public void delete(String id) {
    }
}
