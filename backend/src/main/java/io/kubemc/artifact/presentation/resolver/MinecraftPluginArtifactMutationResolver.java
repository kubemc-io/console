package io.kubemc.artifact.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.artifact.application.plugin.PluginArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftPluginArtifact;

@GraphQLApi
public class MinecraftPluginArtifactMutationResolver {

    @Inject
    PluginArtifactService pluginArtifactService;

    @Mutation
    public MinecraftPluginArtifact minecraftPluginArtifactCreate(String name, String version, String platform,
            String downloadUrl, String sha256) {
        return MinecraftPluginArtifact
                .from(pluginArtifactService.create(name, version, platform, downloadUrl, sha256));
    }

    @Mutation
    public boolean minecraftPluginArtifactDelete(@Id String id) {
        pluginArtifactService.delete(id);
        return true;
    }
}
