package org.example.decorator;

import org.example.base.BasePizza;

public class CheeseTopping implements ToppingDecorator {

    private BasePizza basePizza;

    public CheeseTopping(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return this.basePizza.cost() + 10;
    }
}
