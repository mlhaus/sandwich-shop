package com.codesignal.infrastructure;

import jakarta.annotation.PostConstruct; // Ensure you import jakarta, not javax, for Spring Boot 3+
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Grill {

    @PostConstruct
    public void heatUp() {
        System.out.println("--- GRILL: Heating up coils... ---");
    }

    public void cook() {
        System.out.println("Grill: Sizzling noises...");
    }

    @PreDestroy
    public void coolDown() {
        System.out.println("--- GRILL: Cooling down and cleaning... ---");
    }
}