package io.kubemc.artifact.presentation.model;

import io.kubemc.artifact.domain.mod.ModArtifact;
import io.kubemc.common.presentation.graphql.Node;

public class MinecraftModArtifact implements Node {
    private final String id;
    private final String name;
    private final String version;
    private final String minecraftVersion;
    private final String loader;
    private final String downloadUrl;
    private final String sha256;

    public MinecraftModArtifact(String id, String name, String version, String minecraftVersion, String loader,
            String downloadUrl, String sha256) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.minecraftVersion = minecraftVersion;
        this.loader = loader;
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
    }

    public static MinecraftModArtifact from(ModArtifact artifact) {
        if (artifact == null) {
            return null;
        }
        return new MinecraftModArtifact(artifact.getId(), artifact.getName(), artifact.getVersion(),
                artifact.getMinecraftVersion(), artifact.getLoader(), artifact.getDownloadUrl(), artifact.getSha256());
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

    public String getLoader() {
        return loader;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public String getSha256() {
        return sha256;
    }
}
