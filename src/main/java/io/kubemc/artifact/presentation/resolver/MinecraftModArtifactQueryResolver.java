package io.kubemc.artifact.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.artifact.application.mod.ModArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftModArtifact;
import io.kubemc.artifact.presentation.model.MinecraftModArtifactConnection;
import io.kubemc.common.presentation.graphql.PageInfo;

@GraphQLApi
public class MinecraftModArtifactQueryResolver {

    @Inject
    ModArtifactService modArtifactService;

    @Query
    public MinecraftModArtifact minecraftModArtifact(@Id String id) {
        return MinecraftModArtifact.from(modArtifactService.findById(id));
    }

    @Query
    public MinecraftModArtifactConnection minecraftModArtifacts() {
        return new MinecraftModArtifactConnection(Collections.emptyList(), new PageInfo());
    }
}
