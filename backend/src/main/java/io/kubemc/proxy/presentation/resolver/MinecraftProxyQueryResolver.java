package io.kubemc.proxy.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.proxy.application.ProxyService;
import io.kubemc.proxy.presentation.model.MinecraftProxy;
import io.kubemc.proxy.presentation.model.MinecraftProxyConnection;

@GraphQLApi
public class MinecraftProxyQueryResolver {

    @Inject
    ProxyService proxyService;

    @Query
    public MinecraftProxy minecraftProxy(@Id String id) {
        return MinecraftProxy.from(proxyService.findById(id));
    }

    @Query
    public MinecraftProxyConnection minecraftProxies() {
        return new MinecraftProxyConnection(Collections.emptyList(), new PageInfo());
    }
}
