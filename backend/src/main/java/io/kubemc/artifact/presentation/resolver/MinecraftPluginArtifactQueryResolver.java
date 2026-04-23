package io.kubemc.artifact.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.artifact.application.plugin.PluginArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftPluginArtifact;
import io.kubemc.artifact.presentation.model.MinecraftPluginArtifactConnection;
import io.kubemc.common.presentation.graphql.PageInfo;

@GraphQLApi
public class MinecraftPluginArtifactQueryResolver {

    @Inject
    PluginArtifactService pluginArtifactService;

    @Query
    public MinecraftPluginArtifact minecraftPluginArtifact(@Id String id) {
        return MinecraftPluginArtifact.from(pluginArtifactService.findById(id));
    }

    @Query
    public MinecraftPluginArtifactConnection minecraftPluginArtifacts() {
        return new MinecraftPluginArtifactConnection(Collections.emptyList(), new PageInfo());
    }
}
