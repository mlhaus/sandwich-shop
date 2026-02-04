package com.codesignal.infrastructure;

import org.springframework.stereotype.Repository;

@Repository // Specialized @Component for Data Access
public class Fridge {
    public boolean checkStock() {
        System.out.println("Fridge: Checking ingredients...");
        return true;
    }
}