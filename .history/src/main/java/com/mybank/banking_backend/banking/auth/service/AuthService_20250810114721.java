package com.mybank.banking_backend.banking.auth.service;

import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mybank.banking_backend.banking.auth.dto.*;
import com.mybank.banking_backend.banking.auth.model.*;
import com.mybank.banking_backend.banking.auth.repository.RoleRepository;
import com.mybank.banking_backend.banking.auth.repository.UserRepository;
import com.mybank.banking_backend.banking.auth.security.JwtTokenProvider;

import org.springframework.security.core.Authentication;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final AuthenticationManager authManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwt;

    public AuthService(AuthenticationManager am,
                       UserRepository ur,
                       RoleRepository rr,
                       PasswordEncoder pe,
                       JwtTokenProvider jwt) {
        this.authManager = am;
        this.userRepository = ur;
        this.roleRepository = rr;
        this.passwordEncoder = pe;
        this.jwt = jwt;
    }

    public void register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("username already exists");
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setEnabled(true);

        // assign role if exists; fallback to CUSTOMER
        String roleName = (req.getRole() == null || req.getRole().isBlank()) ? "CUSTOMER" : req.getRole();
        Role r = roleRepository.findByName(roleName).orElseThrow(
                () -> new IllegalArgumentException("role not found: " + roleName));
        u.getRoles().add(r);

        userRepository.save(u);
    }

    public LoginResponse authenticate(LoginRequest req) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword());
        Authentication a = authManager.authenticate(token);

        // load user and build roles/actions for token claims
        User u = userRepository.findByUsername(req.getUsername()).orElseThrow();

        List<String> roles = u.getRoles().stream().map(Role::getName).collect(Collectors.toList());
        List<String> actions = u.getRoles().stream()
                .flatMap(r -> r.getActions().stream())
                .map(Action::getName)
                .distinct()
                .collect(Collectors.toList());

        String accessToken = jwt.createToken(u.getUsername(), roles, actions);
        return new LoginResponse(accessToken);
    }
}
