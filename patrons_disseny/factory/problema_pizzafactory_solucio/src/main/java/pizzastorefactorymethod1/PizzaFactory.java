package main.java.pizzastorefactorymethod1;

import pizzastoresimplefactory1.Pizza;

public abstract class PizzaFactory {
    public Pizza orderPizza() {
        Pizza pizza = createPizza();
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }

    public abstract Pizza createPizza();
}
