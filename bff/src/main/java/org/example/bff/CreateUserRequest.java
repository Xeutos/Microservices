package org.example.bff;

import java.util.Set;

public record CreateUserRequest(String username, String password, Set<String> roles) {
}
