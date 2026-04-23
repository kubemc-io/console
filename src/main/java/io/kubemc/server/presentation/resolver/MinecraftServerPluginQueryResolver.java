package io.kubemc.server.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.server.application.ServerPluginService;
import io.kubemc.server.presentation.model.MinecraftServerPlugin;
import io.kubemc.server.presentation.model.MinecraftServerPluginConnection;

@GraphQLApi
public class MinecraftServerPluginQueryResolver {

    @Inject
    ServerPluginService serverPluginService;

    @Query
    public MinecraftServerPlugin minecraftServerPlugin(@Id String id) {
        return MinecraftServerPlugin.from(serverPluginService.findById(id));
    }

    @Query
    public MinecraftServerPluginConnection minecraftServerPlugins() {
        return new MinecraftServerPluginConnection(Collections.emptyList(), new PageInfo());
    }
}
