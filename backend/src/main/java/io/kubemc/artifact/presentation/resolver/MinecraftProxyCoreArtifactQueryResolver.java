package io.kubemc.artifact.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.artifact.application.core.ProxyCoreArtifactService;
import io.kubemc.artifact.presentation.model.MinecraftProxyCoreArtifact;
import io.kubemc.artifact.presentation.model.MinecraftProxyCoreArtifactConnection;
import io.kubemc.common.presentation.graphql.PageInfo;

@GraphQLApi
public class MinecraftProxyCoreArtifactQueryResolver {

    @Inject
    ProxyCoreArtifactService proxyCoreArtifactService;

    @Query
    public MinecraftProxyCoreArtifact minecraftProxyCoreArtifact(@Id String id) {
        return MinecraftProxyCoreArtifact.from(proxyCoreArtifactService.findById(id));
    }

    @Query
    public MinecraftProxyCoreArtifactConnection minecraftProxyCoreArtifacts() {
        return new MinecraftProxyCoreArtifactConnection(Collections.emptyList(), new PageInfo());
    }
}
