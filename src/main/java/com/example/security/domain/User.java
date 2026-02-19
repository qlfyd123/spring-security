package com.example.security.domain;

import com.example.security.repository.Role;
import lombok.Builder;

@Builder
public record User(
    Long id,
    String userId,
    String userName,
    String password,
    Role role
)
{

}
