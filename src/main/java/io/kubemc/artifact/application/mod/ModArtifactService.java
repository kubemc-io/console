package io.kubemc.artifact.application.mod;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.artifact.domain.mod.ModArtifact;

@ApplicationScoped
public class ModArtifactService {
    public ModArtifact findById(String id) {
        return null;
    }

    public List<ModArtifact> findAll() {
        return List.of();
    }

    public ModArtifact create(String name, String version, String minecraftVersion, String loader, String downloadUrl,
            String sha256) {
        return null;
    }

    public void delete(String id) {
    }
}
