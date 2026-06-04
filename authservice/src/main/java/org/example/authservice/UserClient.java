package org.example.authservice;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserClient {

    private final RestClient restClient =
            RestClient.builder()
                    .baseUrl("http://localhost:8081")
                    .build();

    public UserDto findByUsername(String username) {
        return restClient.get()
                .uri("/internal/users/username/{username}", username)
                .retrieve()
                .body(UserDto.class);
    }
}
