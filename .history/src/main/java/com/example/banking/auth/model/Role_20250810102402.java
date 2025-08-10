package com.example.banking.auth.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // e.g., ADMIN, TELLER

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "role_actions",
        joinColumns = @JoinColumn(name = "role_id"),
        inverseJoinColumns = @JoinColumn(name = "action_id")
    )
    private Set<Action> actions = new HashSet<>();

    public Role() {}

    public Role(String name) {
        this.name = name;
    }

    // getters & setters
}
