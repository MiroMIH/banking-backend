package com.example.banking.auth.model;

import jakarta.persistence.*;

@Entity
@Table(name = "actions")
public class Action {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // e.g., ACCOUNT_VIEW, ACCOUNT_TRANSFER

    public Action() {}

    public Action(String name) {
        this.name = name;
    }

    // getters & setters
}
