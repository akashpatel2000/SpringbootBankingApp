package com.example.demo;

import com.example.demo.entity.Account;
import com.example.demo.repository.BankRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final BankRepository repository;

    public DataSeeder(BankRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            repository.save(new Account(1001, 5000, "Alice Smith"));
            repository.save(new Account(1002, 15000, "Bob Jones"));
            repository.save(new Account(1003, 7500, "Charlie Brown"));
        }
    }
}
