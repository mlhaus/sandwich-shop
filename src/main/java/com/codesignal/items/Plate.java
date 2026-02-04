package com.codesignal.items;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // Gives a NEW instance every time we ask for it
public class Plate {
    public Plate() {
        System.out.println("Plate: Grabbed a fresh plate from the stack.");
    }
}