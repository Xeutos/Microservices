package org.example.userservice.service;

import jakarta.transaction.Transactional;
import org.example.userservice.dto.CreateUserRequest;
import org.example.userservice.dto.UserDto;
import org.example.userservice.entity.User;
import org.example.userservice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User create(CreateUserRequest request) {

        if (repository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        String encodedPassword = passwordEncoder.encode(request.password());
        User user = new User();
        user.setUsername(request.username());
        user.setPassword(encodedPassword);


        return repository.save(user);
    }

    public User get(UUID id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("User not fount"));
    }

    public List<User> getALL() {
        return repository.findAll();
    }

    public User update(
            UUID id,
            String username) {

        User user = repository.findById(id)
                .orElseThrow();

        user.setUsername(username);

        return repository.save(user);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public UserDto findByUsername(String username) {
        User user = repository.findByUsername(username);
        return new UserDto(user.getUsername(), user.getPassword());
    }
}
