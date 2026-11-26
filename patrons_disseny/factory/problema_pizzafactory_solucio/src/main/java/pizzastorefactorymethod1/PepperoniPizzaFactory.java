package main.java.pizzastorefactorymethod1;

import pizzastoresimplefactory1.Pizza;
public class PepperoniPizzaFactory extends PizzaFactory {
    @Override
    public Pizza createPizza() {
        return new PepperoniPizza();
    }
}
