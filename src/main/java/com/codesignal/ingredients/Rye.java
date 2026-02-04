package com.codesignal.ingredients;
import org.springframework.stereotype.Component;

@Component
public class Rye implements Bread {
    @Override
    public String getName() { return "Rye Bread"; }
}