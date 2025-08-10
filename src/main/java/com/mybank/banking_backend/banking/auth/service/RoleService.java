package com.mybank.banking_backend.banking.auth.service;

import org.springframework.stereotype.Service;

import com.mybank.banking_backend.banking.auth.model.Role;
import com.mybank.banking_backend.banking.auth.repository.RoleRepository;

import java.util.Optional;

@Service
public class RoleService {
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role createRole(String name) {
        Role role = new Role();
        role.setName(name);
        return roleRepository.save(role);
    }

    public Optional<Role> findByName(String name) {
        return roleRepository.findByName(name);
    }
}
