package com.mybank.banking_backend.banking.auth.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // any authenticated user can call this
    @GetMapping("/me")
    public String me() {
        return "current-user";
    }

    // only users with the ACTION_ACCOUNT_TRANSFER authority (granted by role->action) can do transfers
    @PreAuthorize("hasAuthority('ACTION_ACCOUNT_TRANSFER')")
    @PostMapping("/transfer-demo")
    public String transferDemo() {
        return "transfer allowed";
    }
}
