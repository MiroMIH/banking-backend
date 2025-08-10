package com.mybank.banking_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.example.banking.auth", "com.mybank.banking_backend"})
@EnableJpaRepositories("com.example.banking.auth.repository")
public class BankingBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankingBackendApplication.class, args);
    }
}
