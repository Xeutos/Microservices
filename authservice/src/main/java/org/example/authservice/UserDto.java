package org.example.authservice;

import java.util.Set;

public record UserDto(
        String username,
        String password,
        Set<String> roles
) {
}
