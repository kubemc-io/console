package io.kubemc.artifact.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.artifact.application.resourcepack.ResourcePackArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftResourcePackArtifact;

@GraphQLApi
public class MinecraftResourcePackArtifactMutationResolver {

    @Inject
    ResourcePackArtifactService resourcePackArtifactService;

    @Mutation
    public MinecraftResourcePackArtifact minecraftResourcePackArtifactCreate(String name, String version,
            String downloadUrl, String sha256) {
        return MinecraftResourcePackArtifact
                .from(resourcePackArtifactService.create(name, version, downloadUrl, sha256));
    }

    @Mutation
    public boolean minecraftResourcePackArtifactDelete(@Id String id) {
        resourcePackArtifactService.delete(id);
        return true;
    }
}
