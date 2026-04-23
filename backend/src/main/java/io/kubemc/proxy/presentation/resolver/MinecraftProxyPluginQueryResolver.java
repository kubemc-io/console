package io.kubemc.proxy.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.proxy.application.ProxyPluginService;
import io.kubemc.proxy.presentation.model.MinecraftProxyPlugin;
import io.kubemc.proxy.presentation.model.MinecraftProxyPluginConnection;

@GraphQLApi
public class MinecraftProxyPluginQueryResolver {

    @Inject
    ProxyPluginService proxyPluginService;

    @Query
    public MinecraftProxyPlugin minecraftProxyPlugin(@Id String id) {
        return MinecraftProxyPlugin.from(proxyPluginService.findById(id));
    }

    @Query
    public MinecraftProxyPluginConnection minecraftProxyPlugins() {
        return new MinecraftProxyPluginConnection(Collections.emptyList(), new PageInfo());
    }
}
