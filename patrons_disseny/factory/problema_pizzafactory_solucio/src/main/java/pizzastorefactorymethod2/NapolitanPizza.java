package main.java.pizzastorefactorymethod2;


public abstract class NapolitanPizza extends Pizza {
    public NapolitanPizza(String mainIngredient) {
        super("Napolitan Style " + mainIngredient + " Pizza", "Marinara Tomato Sauce", mainIngredient);
    }

    public void handStretch() {
        System.out.println("Hand-stretching dough for " + getName());
    }

    @Override
    public void shapeDough() {
        handStretch();
    }
}
