package org.example.bff;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizedClientRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServletOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class BffConfig {

    @Bean
    SecurityFilterChain security(HttpSecurity http) {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/v1/users").permitAll()
                        .requestMatchers("/api/v1/**").authenticated()
                        .anyRequest().permitAll()
                )
                .csrf(AbstractHttpConfigurer::disable)
                .oauth2Login(oauth -> oauth
                        .defaultSuccessUrl("http://localhost:3000/index.html", true)
                )
                .oauth2Client(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    WebClient webClient(
            ClientRegistrationRepository registrations,
            OAuth2AuthorizedClientRepository clients) {

        var oauth =
                new ServletOAuth2AuthorizedClientExchangeFilterFunction(
                        registrations,
                        clients);

        oauth.setDefaultOAuth2AuthorizedClient(true);

        return WebClient.builder()
                .apply(oauth.oauth2Configuration())
                .build();
    }
}
