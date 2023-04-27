package org.example.decorator;

import org.example.base.BasePizza;

public class MushroomTopping implements ToppingDecorator {

    private BasePizza basePizza;

    public MushroomTopping(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return this.basePizza.cost() + 20;
    }
}
