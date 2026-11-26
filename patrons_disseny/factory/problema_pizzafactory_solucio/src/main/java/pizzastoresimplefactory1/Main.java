package pizzastoresimplefactory1;

public class Main {
    public static void main(String[] args) {
        PizzaFactory factory = new PizzaFactory();

        Pizza cheesePizza = factory.orderPizza("cheese");
        System.out.println("Delivered: " + cheesePizza.getName());

        Pizza veggiePizza = factory.orderPizza("veggie");
        System.out.println("Delivered: " + veggiePizza.getName());
    }
}
