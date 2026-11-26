package main.java.pizzastorefactorymethod1;

import pizzastoresimplefactory1.Pizza;
public class VeggiePizzaFactory extends PizzaFactory {
    @Override
    public Pizza createPizza() {
        return new VeggiePizza();
    }
}
