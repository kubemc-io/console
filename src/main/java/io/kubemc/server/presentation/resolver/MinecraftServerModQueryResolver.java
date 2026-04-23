package io.kubemc.server.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.server.application.ServerModService;
import io.kubemc.server.presentation.model.MinecraftServerMod;
import io.kubemc.server.presentation.model.MinecraftServerModConnection;

@GraphQLApi
public class MinecraftServerModQueryResolver {

    @Inject
    ServerModService serverModService;

    @Query
    public MinecraftServerMod minecraftServerMod(@Id String id) {
        return MinecraftServerMod.from(serverModService.findById(id));
    }

    @Query
    public MinecraftServerModConnection minecraftServerMods() {
        return new MinecraftServerModConnection(Collections.emptyList(), new PageInfo());
    }
}
