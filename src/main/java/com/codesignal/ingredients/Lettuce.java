package com.codesignal.ingredients;
import org.springframework.stereotype.Component;

@Component
public class Lettuce implements Ingredient {
    @Override
    public String getName() { return "Crisp Lettuce"; }
}