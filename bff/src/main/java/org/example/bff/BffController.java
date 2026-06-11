package org.example.bff;

import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
public class BffController {

    private final WebClient webClient;

    public BffController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping("/users")
    public Mono<List<UserDto>> getUsers(@RegisteredOAuth2AuthorizedClient("authservice")
                                        OAuth2AuthorizedClient client) {

        return webClient
                .get()
                .uri("http://localhost:8081/users")
                .headers(h -> h.setBearerAuth(client.getAccessToken().getTokenValue()))
                .retrieve()
                .bodyToFlux(UserDto.class)
                .collectList();
    }

    @PostMapping("/users")
    public Mono<UserDto> createUser(
            @RequestBody CreateUserRequest request,
            @RegisteredOAuth2AuthorizedClient("authservice")
            OAuth2AuthorizedClient client) {

        return webClient
                .post()
                .uri("http://localhost:8081/users")
                .headers(h -> h.setBearerAuth(client.getAccessToken().getTokenValue()))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(UserDto.class);
    }

    @GetMapping("/messages")
    public Mono<List<MessageDto>> getMessages(
            @RegisteredOAuth2AuthorizedClient("authservice")
            OAuth2AuthorizedClient client) {

        return webClient
                .get()
                .uri("http://localhost:8082")
                .headers(h -> h.setBearerAuth(client.getAccessToken().getTokenValue()))
                .retrieve()
                .bodyToFlux(MessageDto.class)
                .collectList();
    }

    @PostMapping("/messages")
    public Mono<MessageDto> sendMessage(
            @RequestBody SendMessageRequest request,
            @RegisteredOAuth2AuthorizedClient("authservice")
            OAuth2AuthorizedClient client) {

        return webClient
                .post()
                .uri("http://localhost:8082")
                .headers(h -> h.setBearerAuth(client.getAccessToken().getTokenValue()))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(MessageDto.class);
    }
}
