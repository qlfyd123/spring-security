package com.example.security.repository;

public enum Role {
    ADMIN("ADMIN"),
    USER("USER"),
    MANAGER("MANAGER");

    public final String name;

    Role(String role) {
        this.name = role;
    }
}
