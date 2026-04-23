package io.kubemc.artifact.application.resourcepack;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.artifact.domain.resourcepack.ResourcePackArtifact;

@ApplicationScoped
public class ResourcePackArtifactService {
    public ResourcePackArtifact findById(String id) {
        return null;
    }

    public List<ResourcePackArtifact> findAll() {
        return List.of();
    }

    public ResourcePackArtifact create(String name, String version, String downloadUrl, String sha256) {
        return null;
    }

    public void delete(String id) {
    }
}
