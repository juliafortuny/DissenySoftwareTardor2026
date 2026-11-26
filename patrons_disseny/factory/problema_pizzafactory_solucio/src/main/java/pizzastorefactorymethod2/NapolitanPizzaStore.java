package main.java.pizzastorefactorymethod2;


public class NapolitanPizzaStore extends PizzaStore {
    @Override
    public Pizza createPizza(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Pizza type must not be null");
        }
        switch (type) {
            case "cheese":
                return new NapolitanCheesePizza();
            case "pepperoni":
                return new NapolitanPepperoniPizza();
            case "clam":
                return new NapolitanClamPizza();
            case "veggie":
                return new NapolitanVeggiePizza();
            default:
                throw new IllegalArgumentException("Unknown pizza type: " + type);
        }
    }
}
