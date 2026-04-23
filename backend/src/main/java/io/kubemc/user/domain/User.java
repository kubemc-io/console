package io.kubemc.user.domain;

public class User {
    private String id;
    private String username;
    private String email;
    private String passwordHash;
    private UserRole role;

    public User() {
    }

    public User(String id, String username, String email, String passwordHash, UserRole role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public UserRole getRole() {
        return role;
    }
}
