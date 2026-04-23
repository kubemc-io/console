package io.kubemc.user.presentation.model;

import io.kubemc.common.presentation.graphql.Node;
import io.kubemc.user.domain.UserRole;

public class User implements Node {
    private final String id;
    private final String username;
    private final String email;
    private final UserRole role;

    public User(String id, String username, String email, UserRole role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    public static User from(io.kubemc.user.domain.User user) {
        if (user == null) {
            return null;
        }
        return new User(user.getId(), user.getUsername(), user.getEmail(), user.getRole());
    }

    @Override
    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }
}
