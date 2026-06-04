package org.example.userservice.controller;

import org.example.userservice.service.UserService;
import org.example.userservice.dto.CreateUserRequest;
import org.example.userservice.dto.UpdateUserRequest;
import org.example.userservice.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getALL() {
        return service.getALL();
    }

    @GetMapping("/{id}")
    public User get(
            @PathVariable UUID id) {
        return service.get(id);
    }

    @PostMapping
    public User create(
            @RequestBody CreateUserRequest request) {
        return service.create(
                request.username(),
                request.password(),
                request.roles());
    }

    @PutMapping("/{id}")
    public User update(
            @PathVariable UUID id,
            @RequestBody UpdateUserRequest request) {

        return service.update(
                id,
                request.username(),
                request.roles());
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable UUID id) {

        service.delete(id);
    }

}
