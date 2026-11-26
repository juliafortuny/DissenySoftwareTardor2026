package main.java.pizzastorefactorymethod1;

import pizzastoresimplefactory1.Pizza;
import pizzastoresimplefactory1.ClamPizza;

public class ClamPizzaFactory extends PizzaFactory {
    @Override
    public Pizza createPizza() {
        return new ClamPizza();
    }
}
