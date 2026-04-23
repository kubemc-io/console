package io.kubemc.server.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.server.application.ServerService;
import io.kubemc.server.presentation.model.MinecraftServer;

@GraphQLApi
public class MinecraftServerMutationResolver {

    @Inject
    ServerService serverService;

    @Mutation
    public MinecraftServer minecraftServerCreate(String name) {
        return MinecraftServer.from(serverService.create(name));
    }

    @Mutation
    public boolean minecraftServerDelete(@Id String id) {
        serverService.delete(id);
        return true;
    }
}
