package com.mybank.banking_backend.banking.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mybank.banking_backend.banking.auth.model.Action;

import java.util.Optional;

public interface ActionRepository extends JpaRepository<Action, Long> {
    Optional<Action> findByName(String name);
}
