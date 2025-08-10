package com.mybank.banking_backend.banking.auth.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.mybank.banking_backend.banking.auth.model.Action;
import com.mybank.banking_backend.banking.auth.model.Role;
import com.mybank.banking_backend.banking.auth.model.User;
import com.mybank.banking_backend.banking.auth.repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository repo) {
        this.userRepository = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Set<GrantedAuthority> authorities = new HashSet<>();

        // Add role-based authorities (prefix ROLE_)
        for (Role r : u.getRoles()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + r.getName()));
            // add action-level authorities
            for (Action a : r.getActions()) {
                authorities.add(new SimpleGrantedAuthority("ACTION_" + a.getName()));
            }
        }

        return org.springframework.security.core.userdetails.User.withUsername(u.getUsername())
                .password(u.getPassword())
                .authorities(authorities)
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(!u.isEnabled())
                .build();
    }
}
