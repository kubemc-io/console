package io.kubemc.proxy.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.proxy.application.ProxyPluginService;
import io.kubemc.proxy.presentation.model.MinecraftProxyPlugin;

@GraphQLApi
public class MinecraftProxyPluginMutationResolver {

    @Inject
    ProxyPluginService proxyPluginService;

    @Mutation
    public MinecraftProxyPlugin minecraftProxyPluginCreate(String name) {
        return MinecraftProxyPlugin.from(proxyPluginService.create(name));
    }

    @Mutation
    public boolean minecraftProxyPluginDelete(@Id String id) {
        proxyPluginService.delete(id);
        return true;
    }
}
