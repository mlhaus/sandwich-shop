package com.codesignal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication // Auto-configures the app and scans for components [cite: 23, 136]
public class SandwichShopApplication {

    public static void main(String[] args) {
        // This launches the container and creates all the beans [cite: 139]
        SpringApplication.run(SandwichShopApplication.class, args);
    }

    // This bean triggers our logic once the application is ready.
    @Bean
    public CommandLineRunner run(Chef chef) {
        return args -> {
            System.out.println("--- RESTAURANT OPEN ---");
            chef.prepareOrder();

            // To prove Plate is prototype, let's ask for another order:
            System.out.println("\n--- SECOND ORDER ---");
            chef.prepareOrder();

            System.out.println("--- RESTAURANT CLOSING ---");
        };
    }
}