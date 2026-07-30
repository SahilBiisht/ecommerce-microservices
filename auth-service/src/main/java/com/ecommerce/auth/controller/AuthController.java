package com.ecommerce.auth.controller;

import com.ecommerce.auth.model.User;
import com.ecommerce.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping()
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/auth/register")
    public String register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/auth/login")
    public String login(@RequestBody User user) {
        return authService.login(user.getUsername(), user.getPassword());
    }

    @GetMapping("/getall")
    ResponseEntity<List<User>> getAllUser()
    {
        List<User> list = authService.getAllUsers();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}