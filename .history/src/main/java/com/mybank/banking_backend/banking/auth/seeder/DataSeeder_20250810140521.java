package com.mybank.banking_backend.banking.auth.seeder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.mybank.banking_backend.banking.auth.model.Action;
import com.mybank.banking_backend.banking.auth.model.Role;
import com.mybank.banking_backend.banking.auth.model.User;
import com.mybank.banking_backend.banking.auth.repository.ActionRepository;
import com.mybank.banking_backend.banking.auth.repository.RoleRepository;
import com.mybank.banking_backend.banking.auth.repository.UserRepository;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final ActionRepository actionRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(RoleRepository roleRepository, ActionRepository actionRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.actionRepository = actionRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;

    }

    @Override
    public void run(String... args) throws Exception {
        seedActions();
        seedRoles();
        seedSuperAdminRoleWithAllActions();
        seedSuperAdminUser();
    }

    // Seed actions
    private void seedActions() throws Exception {
        if (actionRepository.count() == 0) {
            List<Action> actions = new ArrayList<>();
            try (InputStream is = getClass().getResourceAsStream("/data/actions.csv");
                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                reader.readLine(); // skip header
                String line;
                while ((line = reader.readLine()) != null) {
                    String name = line.trim();
                    if (!name.isEmpty()) {
                        actions.add(new Action(name));
                    }
                }
            }
            actionRepository.saveAll(actions);
        }
    }

    // Seed roles
    private void seedRoles() throws Exception {
        if (roleRepository.count() == 0) {
            List<Role> roles = new ArrayList<>();
            try (InputStream is = getClass().getResourceAsStream("/data/roles.csv");
                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                reader.readLine(); // skip header
                String line;
                while ((line = reader.readLine()) != null) {
                    String name = line.trim();
                    if (!name.isEmpty()) {
                        roles.add(new Role(name));
                    }
                }
            }
            roleRepository.saveAll(roles);
        }
    }

    private void seedSuperAdminRoleWithAllActions() {
        Role superAdminRole = roleRepository.findByName("SUPER_ADMIN").orElse(null);
        if (superAdminRole != null) {
            if (superAdminRole.getActions() == null || superAdminRole.getActions().isEmpty()) {
                // assign all actions to superadmin role
                var allActions = new HashSet<>(actionRepository.findAll());
                superAdminRole.setActions(allActions);
                roleRepository.save(superAdminRole);
            }
        }
    }

    private void seedSuperAdminUser() {
        // Check if superadmin user already exists
        if (userRepository.findByUsername("superadmin").isEmpty()) {
            Role superAdminRole = roleRepository.findByName("SUPER_ADMIN")
                    .orElseThrow(() -> new RuntimeException("SUPER_ADMIN role not found"));

            User superadmin = new User();
            superadmin.setUsername("superadmin");
            superadmin.setPassword(passwordEncoder.encode("admin@25")); // encode password!
            superadmin.setEnabled(true);
            superadmin.setRoles(new HashSet<>());
            superadmin.getRoles().add(superAdminRole);

            userRepository.save(superadmin);
        }
    }
}
