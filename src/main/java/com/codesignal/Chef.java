package com.codesignal;

import com.codesignal.infrastructure.Fridge;
import com.codesignal.infrastructure.Grill;
import com.codesignal.ingredients.Bacon;
import com.codesignal.ingredients.Bread;
import com.codesignal.ingredients.Ingredient;
import com.codesignal.items.Plate;
import org.springframework.beans.factory.ObjectProvider; // Used to get prototype beans on demand
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Chef {

    private final Fridge fridge;
    private final Grill grill;
    private final Bread bread; // Will grab @Primary (Sourdough)
    private final Bacon bacon; // We need a direct reference to Bacon to cook it
    private final List<Ingredient> allIngredients; // Will include everything that implements Ingredient
    // We use ObjectProvider for Prototype beans to ensure we get a fresh one when needed
    private final ObjectProvider<Plate> plateProvider;

    @Autowired
    public Chef(Fridge fridge, Grill grill, @Qualifier("rye") Bread bread, Bacon bacon,
                List<Ingredient> allIngredients, ObjectProvider<Plate> plateProvider) {
        this.fridge = fridge;
        this.grill = grill;
        this.bread = bread;
        this.bacon = bacon;
        this.allIngredients = allIngredients;
        this.plateProvider = plateProvider;
    }

    public void prepareOrder() {
        if (fridge.checkStock()) {
            // Step 1: Prep Work (Grilling)
            // We use the specific Bacon bean to call its specific method
            grill.cook();
            bacon.sizzle();

            // Step 2: Get a fresh plate
            Plate myPlate = plateProvider.getObject();

            // Step 3: Assembly
            System.out.println("Chef: Putting " + bread.getName() + " on the plate.");

            // Step 4: Add all ingredients (This now includes Lettuce, Tomato, Bacon, AND Cheese)
            for (Ingredient topping : allIngredients) {
                System.out.println("Chef: Stacking " + topping.getName());
            }

            // Step 5: Complete
            System.out.println("Chef: Order Up!");
        }
    }
}