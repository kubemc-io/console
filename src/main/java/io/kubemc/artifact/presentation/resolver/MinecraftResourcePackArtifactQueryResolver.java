package io.kubemc.artifact.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.artifact.application.resourcepack.ResourcePackArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftResourcePackArtifact;
import io.kubemc.artifact.presentation.model.MinecraftResourcePackArtifactConnection;
import io.kubemc.common.presentation.graphql.PageInfo;

@GraphQLApi
public class MinecraftResourcePackArtifactQueryResolver {

    @Inject
    ResourcePackArtifactService resourcePackArtifactService;

    @Query
    public MinecraftResourcePackArtifact minecraftResourcePackArtifact(@Id String id) {
        return MinecraftResourcePackArtifact.from(resourcePackArtifactService.findById(id));
    }

    @Query
    public MinecraftResourcePackArtifactConnection minecraftResourcePackArtifacts() {
        return new MinecraftResourcePackArtifactConnection(Collections.emptyList(), new PageInfo());
    }
}
