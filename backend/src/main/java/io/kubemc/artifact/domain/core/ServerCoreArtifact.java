package io.kubemc.artifact.domain.core;

public class ServerCoreArtifact {
    private String id;
    private String name;
    private String version;
    private String minecraftVersion;
    private String downloadUrl;
    private String sha256;

    public ServerCoreArtifact() {
    }

    public ServerCoreArtifact(String id, String name, String version, String minecraftVersion, String downloadUrl,
            String sha256) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.minecraftVersion = minecraftVersion;
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
    }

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
