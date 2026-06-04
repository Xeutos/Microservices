package org.example.userservice.dto;

import java.util.Set;

public record UpdateUserRequest(String username, Set<String> roles) {
}
