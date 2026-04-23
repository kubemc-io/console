package io.kubemc.server.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.server.application.ServerPluginService;
import io.kubemc.server.presentation.model.MinecraftServerPlugin;

@GraphQLApi
public class MinecraftServerPluginMutationResolver {

    @Inject
    ServerPluginService serverPluginService;

    @Mutation
    public MinecraftServerPlugin minecraftServerPluginCreate(String name) {
        return MinecraftServerPlugin.from(serverPluginService.create(name));
    }

    @Mutation
    public boolean minecraftServerPluginDelete(@Id String id) {
        serverPluginService.delete(id);
        return true;
    }
}
