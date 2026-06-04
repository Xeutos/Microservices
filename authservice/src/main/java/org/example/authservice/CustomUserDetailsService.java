package org.example.authservice;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserClient userClient;

    public CustomUserDetailsService(
            UserClient userClient) {
        this.userClient = userClient;
    }

    @Override
    public UserDetails loadUserByUsername(
            String username) {

        UserDto user =
                userClient.findByUsername(username);

        return User.builder()
                .username(user.username())
                .password(user.password()) // already BCrypt encoded
                .authorities(
                        user.roles()
                                .stream()
                                .map(r -> "ROLE_" + r)
                                .toArray(String[]::new))
                .build();
    }
}
