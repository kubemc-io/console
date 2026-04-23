package io.kubemc.artifact.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.artifact.application.mod.ModArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftModArtifact;

@GraphQLApi
public class MinecraftModArtifactMutationResolver {

    @Inject
    ModArtifactService modArtifactService;

    @Mutation
    public MinecraftModArtifact minecraftModArtifactCreate(String name, String version, String minecraftVersion,
            String loader, String downloadUrl, String sha256) {
        return MinecraftModArtifact
                .from(modArtifactService.create(name, version, minecraftVersion, loader, downloadUrl, sha256));
    }

    @Mutation
    public boolean minecraftModArtifactDelete(@Id String id) {
        modArtifactService.delete(id);
        return true;
    }
}
