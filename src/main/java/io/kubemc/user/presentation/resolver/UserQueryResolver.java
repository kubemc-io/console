package io.kubemc.user.presentation.resolver;

import java.util.Collections;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Query;

import io.kubemc.common.presentation.graphql.PageInfo;
import io.kubemc.user.application.UserService;
import io.kubemc.user.presentation.model.User;
import io.kubemc.user.presentation.model.UserConnection;

@GraphQLApi
public class UserQueryResolver {

    @Inject
    UserService userService;

    @Query
    public User user(@Id String id) {
        return User.from(userService.findById(id));
    }

    @Query
    public UserConnection users() {
        return new UserConnection(Collections.emptyList(), new PageInfo());
    }
}
