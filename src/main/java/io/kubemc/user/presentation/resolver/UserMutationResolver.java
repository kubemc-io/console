package io.kubemc.user.presentation.resolver;

import jakarta.inject.Inject;

import org.eclipse.microprofile.graphql.GraphQLApi;
import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Mutation;

import io.kubemc.user.application.UserService;
import io.kubemc.user.presentation.model.User;

@GraphQLApi
public class UserMutationResolver {

    @Inject
    UserService userService;

    @Mutation
    public User userCreate(String username, String email, String password) {
        return User.from(userService.create(username, email, password));
    }

    @Mutation
    public boolean userDelete(@Id String id) {
        userService.delete(id);
        return true;
    }
}
