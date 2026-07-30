package com.ecommerce.auth.service;

import com.ecommerce.auth.jwt.JwtUtil;
import com.ecommerce.auth.model.User;
import com.ecommerce.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        System.out.println(" user saved  " +  user.getEmail() + "   " + user.getPassword() + "   " + user.getUsername());
        return "User registered";
    }

    public String login(String username, String password) {
        System.out.println("user name " + username + "  password " + password);
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        System.out.println("user found ");

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        System.out.println("password match");
        return jwtUtil.generateToken(username);
    }
    public List<User> getAllUsers()
    {
        List<User> list = this.userRepository.findAll();
        return list;
    }
}
