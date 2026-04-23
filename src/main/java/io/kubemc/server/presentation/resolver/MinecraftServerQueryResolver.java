package io.kubemc.server.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.server.application.ServerService;
import io.kubemc.server.presentation.model.MinecraftServer;
import io.kubemc.server.presentation.model.MinecraftServerConnection;

@GraphQLApi
public class MinecraftServerQueryResolver {

    @Inject
    ServerService serverService;

    @Query
    public MinecraftServer minecraftServer(@Id String id) {
        return MinecraftServer.from(serverService.findById(id));
    }

    @Query
    public MinecraftServerConnection minecraftServers() {
        return new MinecraftServerConnection(Collections.emptyList(), new PageInfo());
    }
}
