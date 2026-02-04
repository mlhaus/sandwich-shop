package com.codesignal.ingredients;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // If we ask for Bread without specifying, give us Sourdough
public class Sourdough implements Bread {
    @Override
    public String getName() { return "Sourdough Bread"; }
}