package main.java.pizzastorefactorymethod1;

import pizzastoresimplefactory1.CheesePizza;
import pizzastoresimplefactory1.Pizza;
public class CheesePizzaFactory extends PizzaFactory {
    @Override
    public Pizza createPizza() {
        return new CheesePizza();
    }
}
