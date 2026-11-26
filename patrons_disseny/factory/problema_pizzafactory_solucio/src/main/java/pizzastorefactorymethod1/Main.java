package main.java.pizzastorefactorymethod1;

import pizzastoresimplefactory1.Pizza;

public class Main {
    public static void main(String[] args) {
        PizzaFactory cheeseStore = new CheesePizzaFactory();
        PizzaFactory veggieStore = new VeggiePizzaFactory();

        Pizza cheesePizza = cheeseStore.orderPizza();
        System.out.println("Delivered: " + cheesePizza.getName());

        Pizza veggiePizza = veggieStore.orderPizza();
        System.out.println("Delivered: " + veggiePizza.getName());
    }
}
