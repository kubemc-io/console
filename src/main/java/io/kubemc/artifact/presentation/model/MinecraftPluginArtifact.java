package io.kubemc.artifact.presentation.model;

import io.kubemc.artifact.domain.plugin.PluginArtifact;
import io.kubemc.common.presentation.graphql.Node;

public class MinecraftPluginArtifact implements Node {
    private final String id;
    private final String name;
    private final String version;
    private final String platform;
    private final String downloadUrl;
    private final String sha256;

    public MinecraftPluginArtifact(String id, String name, String version, String platform, String downloadUrl,
            String sha256) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.platform = platform;
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
    }

    public static MinecraftPluginArtifact from(PluginArtifact artifact) {
        if (artifact == null) {
            return null;
        }
        return new MinecraftPluginArtifact(artifact.getId(), artifact.getName(), artifact.getVersion(),
                artifact.getPlatform(), artifact.getDownloadUrl(), artifact.getSha256());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    public String getPlatform() {
        return platform;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public String getSha256() {
        return sha256;
    }
}
