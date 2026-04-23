package io.kubemc.artifact.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.artifact.application.core.ServerCoreArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftServerCoreArtifact;

@GraphQLApi
public class MinecraftServerCoreArtifactMutationResolver {

    @Inject
    ServerCoreArtifactService serverCoreArtifactService;

    @Mutation
    public MinecraftServerCoreArtifact minecraftServerCoreArtifactCreate(String name, String version,
            String minecraftVersion, String downloadUrl, String sha256) {
        return MinecraftServerCoreArtifact
                .from(serverCoreArtifactService.create(name, version, minecraftVersion, downloadUrl, sha256));
    }

    @Mutation
    public boolean minecraftServerCoreArtifactDelete(@Id String id) {
        serverCoreArtifactService.delete(id);
        return true;
    }
}
