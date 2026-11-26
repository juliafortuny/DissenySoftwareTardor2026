package main.java.pizzastorefactorymethod2;


public class Main {
    public static void main(String[] args) {
        PizzaStore napolitanStore = new NapolitanPizzaStore();
        PizzaStore romanStore = new RomanPizzaStore();

        Pizza napolitanPizza = napolitanStore.orderPizza("cheese");
        System.out.println("Delivered: " + napolitanPizza.getName());

        Pizza romanPizza = romanStore.orderPizza("pepperoni");
        System.out.println("Delivered: " + romanPizza.getName());
    }
}
