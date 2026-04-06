package com.finance.finance.controller;

import com.finance.finance.dto.LoginRequest;
import com.finance.finance.dto.AuthResponse;
import com.finance.finance.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {

        if ("admin".equals(req.getUsername()) && "password".equals(req.getPassword())) {

            String token = jwtUtil.generateToken(req.getUsername(), "ADMIN");
            return new AuthResponse(token);
        }

        if ("analyst".equals(req.getUsername()) && "password".equals(req.getPassword())) {

            String token = jwtUtil.generateToken(req.getUsername(), "ANALYST");
            return new AuthResponse(token);
        }

        if ("viewer".equals(req.getUsername()) && "password".equals(req.getPassword())) {

            String token = jwtUtil.generateToken(req.getUsername(), "VIEWER");
            return new AuthResponse(token);
        }

        throw new RuntimeException("Invalid credentials");
    }
}