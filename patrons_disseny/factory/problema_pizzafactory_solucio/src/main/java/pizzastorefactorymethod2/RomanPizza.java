package main.java.pizzastorefactorymethod2;


public abstract class RomanPizza extends Pizza {
    public RomanPizza(String mainIngredient) {
        super("Roman Style " + mainIngredient + " Pizza", "Plum Tomato Sauce", mainIngredient);
    }

    public void rollout() {
        System.out.println("Rolling out dough for " + getName());
    }

    @Override
    public void shapeDough() {
        rollout();
    }
}
