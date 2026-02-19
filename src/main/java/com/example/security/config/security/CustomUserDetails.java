package com.example.security.config.security;

import com.example.security.repository.Role;
import java.util.Collection;
import java.util.Collections;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private String userName;
    private String password;
    private Role role;


    @Override
    @NonNull
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(role.name));
    }

    @Override
    public @Nullable String getPassword() {
        return this.password;
    }

    @Override
    @NonNull
    public String getUsername() {
        return this.userName;
    }
}
