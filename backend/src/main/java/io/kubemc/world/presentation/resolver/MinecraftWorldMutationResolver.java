package io.kubemc.world.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.world.application.WorldService;
import io.kubemc.world.presentation.model.MinecraftWorld;

@GraphQLApi
public class MinecraftWorldMutationResolver {

    @Inject
    WorldService worldService;

    @Mutation
    public MinecraftWorld minecraftWorldCreate(String name) {
        return MinecraftWorld.from(worldService.create(name));
    }

    @Mutation
    public boolean minecraftWorldDelete(@Id String id) {
        worldService.delete(id);
        return true;
    }
}
