package com.example.aopdemo;

import com.example.aopdemo.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bt2Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt2Application.class, args);
    }

    @Bean
    CommandLineRunner demo(ProductService productService) {
        return args -> {
            try {
                productService.addProduct("Laptop");
            } catch (RuntimeException e) {
                System.out.println("APP: " + e.getMessage());
            }
        };
    }
}
