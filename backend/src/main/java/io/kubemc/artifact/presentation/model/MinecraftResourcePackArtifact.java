package io.kubemc.artifact.presentation.model;

import io.kubemc.artifact.domain.resourcepack.ResourcePackArtifact;
import io.kubemc.common.presentation.graphql.Node;

public class MinecraftResourcePackArtifact implements Node {
    private final String id;
    private final String name;
    private final String version;
    private final String downloadUrl;
    private final String sha256;

    public MinecraftResourcePackArtifact(String id, String name, String version, String downloadUrl, String sha256) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
    }

    public static MinecraftResourcePackArtifact from(ResourcePackArtifact artifact) {
        if (artifact == null) {
            return null;
        }
        return new MinecraftResourcePackArtifact(artifact.getId(), artifact.getName(), artifact.getVersion(),
                artifact.getDownloadUrl(), artifact.getSha256());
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

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public String getSha256() {
        return sha256;
    }
}
