package io.kubemc.user.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import io.kubemc.user.domain.User;

@ApplicationScoped
public class UserService {
    public User findById(String id) {
        return null;
    }

    public List<User> findAll() {
        return List.of();
    }

    public User create(String username, String email, String password) {
        return null;
    }

    public void delete(String id) {
    }
}
