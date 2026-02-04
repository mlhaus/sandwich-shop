package com.codesignal.ingredients;
import org.springframework.stereotype.Component;

@Component
public class Tomato implements Ingredient {
    @Override
    public String getName() { return "Sliced Tomato"; }
}