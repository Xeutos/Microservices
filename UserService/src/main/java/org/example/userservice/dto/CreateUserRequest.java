package org.example.userservice.dto;

import java.util.Set;

public record CreateUserRequest(String username, String password, Set<String> roles) {
}
