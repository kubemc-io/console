package io.kubemc.proxy.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.proxy.application.ProxyService;
import io.kubemc.proxy.presentation.model.MinecraftProxy;

@GraphQLApi
public class MinecraftProxyMutationResolver {

    @Inject
    ProxyService proxyService;

    @Mutation
    public MinecraftProxy minecraftProxyCreate(String name) {
        return MinecraftProxy.from(proxyService.create(name));
    }

    @Mutation
    public boolean minecraftProxyDelete(@Id String id) {
        proxyService.delete(id);
        return true;
    }
}
