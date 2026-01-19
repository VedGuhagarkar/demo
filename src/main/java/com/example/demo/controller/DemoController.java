package com.example.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AuthRequest;
import com.example.demo.dto.AuthResponse;
import com.example.demo.model.AppUser;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;


@RestController
@RequestMapping("/api/demo")
public class DemoController 
{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
    
    

    @PostMapping("/register")
    public String register(@RequestBody AppUser user) 
    {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return "User registered";
    }


     @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) 
    {

        Optional<AppUser> optionalUser =
                userRepository.findFirstByUsername(authRequest.getUsername());
        if (optionalUser.isEmpty()) 
        {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
        AppUser user = optionalUser.get();

        boolean passwordMatches = passwordEncoder.matches(
                authRequest.getPassword(),
                user.getPassword()
        );
        if (!passwordMatches) 
        {
            return ResponseEntity.status(401).body("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}