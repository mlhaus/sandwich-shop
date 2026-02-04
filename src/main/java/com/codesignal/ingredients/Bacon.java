package com.codesignal.ingredients;

import org.springframework.stereotype.Component;

@Component
public class Bacon implements Ingredient {
    @Override
    public String getName() {
        return "Crispy Bacon";
    }

    // A special method only Bacon has
    public void sizzle() {
        System.out.println("Bacon: *Sizzling loudly on the grill*");
    }
}