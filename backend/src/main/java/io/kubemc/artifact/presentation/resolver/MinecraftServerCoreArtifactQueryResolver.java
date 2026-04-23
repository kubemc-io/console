package io.kubemc.artifact.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.artifact.application.core.ServerCoreArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftServerCoreArtifact;
import io.kubemc.artifact.presentation.model.MinecraftServerCoreArtifactConnection;
import io.kubemc.common.presentation.graphql.PageInfo;

@GraphQLApi
public class MinecraftServerCoreArtifactQueryResolver {

    @Inject
    ServerCoreArtifactService serverCoreArtifactService;

    @Query
    public MinecraftServerCoreArtifact minecraftServerCoreArtifact(@Id String id) {
        return MinecraftServerCoreArtifact.from(serverCoreArtifactService.findById(id));
    }

    @Query
    public MinecraftServerCoreArtifactConnection minecraftServerCoreArtifacts() {
        return new MinecraftServerCoreArtifactConnection(Collections.emptyList(), new PageInfo());
    }
}
