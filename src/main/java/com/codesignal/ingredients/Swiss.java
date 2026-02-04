package com.codesignal.ingredients;

import org.springframework.stereotype.Component;

@Component
public class Swiss implements Cheese {
    @Override
    public String getName() {
        return "Swiss Cheese";
    }
}