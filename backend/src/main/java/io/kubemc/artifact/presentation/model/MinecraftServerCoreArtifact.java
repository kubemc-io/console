package io.kubemc.artifact.presentation.model;

import io.kubemc.artifact.domain.core.ServerCoreArtifact;
import io.kubemc.common.presentation.graphql.Node;

public class MinecraftServerCoreArtifact implements Node {
    private final String id;
    private final String name;
    private final String version;
    private final String minecraftVersion;
    private final String downloadUrl;
    private final String sha256;

    public MinecraftServerCoreArtifact(String id, String name, String version, String minecraftVersion,
            String downloadUrl, String sha256) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.minecraftVersion = minecraftVersion;
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
    }

    public static MinecraftServerCoreArtifact from(ServerCoreArtifact artifact) {
        if (artifact == null) {
            return null;
        }
        return new MinecraftServerCoreArtifact(artifact.getId(), artifact.getName(), artifact.getVersion(),
                artifact.getMinecraftVersion(), artifact.getDownloadUrl(), artifact.getSha256());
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

    public String getMinecraftVersion() {
        return minecraftVersion;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public String getSha256() {
        return sha256;
    }
}
