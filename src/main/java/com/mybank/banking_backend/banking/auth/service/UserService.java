package com.mybank.banking_backend.banking.auth.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mybank.banking_backend.banking.auth.model.*;
import com.mybank.banking_backend.banking.auth.repository.*;

import java.util.List;

@Service
public class UserService {

    private final RoleRepository roleRepository;
    private final ActionRepository actionRepository;

    public UserService(RoleRepository rr, ActionRepository ar) {
        this.roleRepository = rr;
        this.actionRepository = ar;
    }

    @Transactional
    public void seedDefaults() {
        // Create actions
        Action view = actionRepository.findByName("ACCOUNT_VIEW").orElseGet(() -> actionRepository.save(new Action("ACCOUNT_VIEW")));
        Action transfer = actionRepository.findByName("ACCOUNT_TRANSFER").orElseGet(() -> actionRepository.save(new Action("ACCOUNT_TRANSFER")));
        Action userManage = actionRepository.findByName("USER_MANAGE").orElseGet(() -> actionRepository.save(new Action("USER_MANAGE")));

        // Create roles and attach actions
        Role customer = roleRepository.findByName("CUSTOMER").orElseGet(() -> {
            Role r = new Role("CUSTOMER");
            r.getActions().add(view);
            return roleRepository.save(r);
        });

        Role teller = roleRepository.findByName("TELLER").orElseGet(() -> {
            Role r = new Role("TELLER");
            r.getActions().add(view);
            r.getActions().add(transfer);
            return roleRepository.save(r);
        });

        Role admin = roleRepository.findByName("ADMIN").orElseGet(() -> {
            Role r = new Role("ADMIN");
            r.getActions().add(view);
            r.getActions().add(transfer);
            r.getActions().add(userManage);
            return roleRepository.save(r);
        });
    }
}
