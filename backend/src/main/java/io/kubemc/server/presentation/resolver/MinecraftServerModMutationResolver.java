package io.kubemc.server.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.server.application.ServerModService;
import io.kubemc.server.presentation.model.MinecraftServerMod;

@GraphQLApi
public class MinecraftServerModMutationResolver {

    @Inject
    ServerModService serverModService;

    @Mutation
    public MinecraftServerMod minecraftServerModCreate(String name) {
        return MinecraftServerMod.from(serverModService.create(name));
    }

    @Mutation
    public boolean minecraftServerModDelete(@Id String id) {
        serverModService.delete(id);
        return true;
    }
}
