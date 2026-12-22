package com.app.dto;

import com.app.entity.Role;

import java.util.Set;

public record UserResponse(
        Long id,
        String email,
        String username,
        Set<Role> roles
) {}
