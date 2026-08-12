package org.example.userservice.controller;

import org.example.userservice.dto.UserDto;
import org.example.userservice.entity.User;
import org.example.userservice.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/internal/users")
public class AuthController {

    public final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @GetMapping("/username/{username}")
    public UserDto getByUsername(@PathVariable String username) {
        return service.findByUsername(username);
    }
}
