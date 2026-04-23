package io.kubemc.artifact.domain.plugin;

public class PluginArtifact {
    private String id;
    private String name;
    private String version;
    private String platform;
    private String downloadUrl;
    private String sha256;

    public PluginArtifact() {
    }

    public PluginArtifact(String id, String name, String version, String platform, String downloadUrl, String sha256) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.platform = platform;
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
