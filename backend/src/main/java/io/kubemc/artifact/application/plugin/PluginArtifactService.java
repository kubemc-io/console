package io.kubemc.artifact.application.plugin;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.artifact.domain.plugin.PluginArtifact;

@ApplicationScoped
public class PluginArtifactService {
    public PluginArtifact findById(String id) {
        return null;
    }

    public List<PluginArtifact> findAll() {
        return List.of();
    }

    public PluginArtifact create(String name, String version, String platform, String downloadUrl, String sha256) {
        return null;
    }

    public void delete(String id) {
    }
}
