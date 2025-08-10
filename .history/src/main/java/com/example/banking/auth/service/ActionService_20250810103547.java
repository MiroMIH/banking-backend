package com.example.banking.auth.service;

import com.example.banking.auth.model.Action;
import com.example.banking.auth.repository.ActionRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ActionService {
    private final ActionRepository actionRepository;

    public ActionService(ActionRepository actionRepository) {
        this.actionRepository = actionRepository;
    }

    public Action createAction(String name) {
        Action action = new Action();
        action.setName(name);
        return actionRepository.save(action);
    }

    public Optional<Action> findByName(String name) {
        return actionRepository.findByName(name);
    }
}
