package com.example.masteringrestapi.controller;

import com.example.masteringrestapi.dto.LoginDTO;
import com.example.masteringrestapi.dto.RegisterDTO;
import com.example.masteringrestapi.entity.User;
import com.example.masteringrestapi.security.JwtUtil;
import com.example.masteringrestapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "Auth")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final org.springframework.security.authentication.AuthenticationProvider authProvider;

    public AuthController(UserService userService, JwtUtil jwtUtil,
                          org.springframework.security.authentication.AuthenticationProvider authProvider) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.authProvider = authProvider;
    }

    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody RegisterDTO dto) {
        User user = userService.register(dto);
        return ResponseEntity.status(201).body(user);
    }

    @Operation(summary = "Login and get JWT")
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginDTO dto) {
        Authentication authentication = authProvider.authenticate(
            new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", authentication.getAuthorities().stream().map(a -> a.getAuthority()).toList());
        String token = jwtUtil.generateToken(dto.getUsername(), claims);
        Map<String, Object> resp = new HashMap<>();
        resp.put("access_token", token);
        resp.put("token_type", "Bearer");
        return ResponseEntity.ok(resp);
    }

    @Operation(summary = "Get your own profile (requires token)")
    @GetMapping("/me")
    public ResponseEntity<User> me() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(userService.findByUsername(username));
    }
}
