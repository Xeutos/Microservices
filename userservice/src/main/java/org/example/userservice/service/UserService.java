package org.example.userservice.service;

import org.example.userservice.entity.User;
import org.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository repository;


    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(
            String username,
            String password,
            Set<String> roles) {

        if (repository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRoles(roles);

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
            String username,
            Set<String> roles) {

        User user = repository.findById(id)
                .orElseThrow();

        user.setUsername(username);
        user.setRoles(roles);

        return repository.save(user);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
