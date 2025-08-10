package com.mybank.banking_backend.banking.auth.seeder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.mybank.banking_backend.banking.auth.model.Action;
import com.mybank.banking_backend.banking.auth.model.Role;
import com.mybank.banking_backend.banking.auth.repository.ActionRepository;
import com.mybank.banking_backend.banking.auth.repository.RoleRepository;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final ActionRepository actionRepository;

    public DataSeeder(RoleRepository roleRepository, ActionRepository actionRepository) {
        this.roleRepository = roleRepository;
        this.actionRepository = actionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        seedActions();
        seedRoles();
        // Optionally link roles and actions here if needed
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
}
