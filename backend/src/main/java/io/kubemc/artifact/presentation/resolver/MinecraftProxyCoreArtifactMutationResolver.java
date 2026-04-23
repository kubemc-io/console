package io.kubemc.artifact.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.artifact.application.core.ProxyCoreArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftProxyCoreArtifact;

@GraphQLApi
public class MinecraftProxyCoreArtifactMutationResolver {

    @Inject
    ProxyCoreArtifactService proxyCoreArtifactService;

    @Mutation
    public MinecraftProxyCoreArtifact minecraftProxyCoreArtifactCreate(String name, String version,
            String minecraftVersion, String downloadUrl, String sha256) {
        return MinecraftProxyCoreArtifact
                .from(proxyCoreArtifactService.create(name, version, minecraftVersion, downloadUrl, sha256));
    }

    @Mutation
    public boolean minecraftProxyCoreArtifactDelete(@Id String id) {
        proxyCoreArtifactService.delete(id);
        return true;
    }
}
