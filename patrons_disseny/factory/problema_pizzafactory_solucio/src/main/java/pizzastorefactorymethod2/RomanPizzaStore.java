package main.java.pizzastorefactorymethod2;


public class RomanPizzaStore extends PizzaStore {
    @Override
    public Pizza createPizza(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Pizza type must not be null");
        }
        switch (type) {
            case "cheese":
                return new RomanCheesePizza();
            case "pepperoni":
                return new RomanPepperoniPizza();
            case "clam":
                return new RomanClamPizza();
            case "veggie":
                return new RomanVeggiePizza();
            default:
                throw new IllegalArgumentException("Unknown pizza type: " + type);
        }
    }
}
