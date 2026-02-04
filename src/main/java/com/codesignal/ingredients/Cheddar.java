package com.codesignal.ingredients;

import org.springframework.stereotype.Component;

@Component
public class Cheddar implements Cheese {
    @Override
    public String getName() {
        return "Sharp Cheddar";
    }
}