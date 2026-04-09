package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import com.example.demo.model.*;
import com.example.demo.repository.*;

@SpringBootApplication
public class Exp8Application {

    public static void main(String[] args) {
        SpringApplication.run(Exp8Application.class, args);
    }

    // ✅ OUTSIDE main method
    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("iPhone", "Electronics", 80000));
            repo.save(new Product("Laptop", "Electronics", 60000));
            repo.save(new Product("Shoes", "Fashion", 3000));
            repo.save(new Product("Watch", "Fashion", 5000));
            repo.save(new Product("Chair", "Furniture", 7000));
        };
    }
}
