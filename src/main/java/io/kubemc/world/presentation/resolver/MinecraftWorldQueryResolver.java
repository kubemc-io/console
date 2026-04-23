package io.kubemc.world.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.world.application.WorldService;
import io.kubemc.world.presentation.model.MinecraftWorld;
import io.kubemc.world.presentation.model.MinecraftWorldConnection;

@GraphQLApi
public class MinecraftWorldQueryResolver {

    @Inject
    WorldService worldService;

    @Query
    public MinecraftWorld minecraftWorld(@Id String id) {
        return MinecraftWorld.from(worldService.findById(id));
    }

    @Query
    public MinecraftWorldConnection minecraftWorlds() {
        return new MinecraftWorldConnection(Collections.emptyList(), new PageInfo());
    }
}
