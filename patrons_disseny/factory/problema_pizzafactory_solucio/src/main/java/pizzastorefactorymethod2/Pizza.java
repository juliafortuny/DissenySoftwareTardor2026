package main.java.pizzastorefactorymethod2;

public abstract class Pizza {
    private final String name;
    private final String sauce;
    private final String mainIngredient;

    public Pizza(String name, String sauce, String mainIngredient) {
        this.name = name;
        this.sauce = sauce;
        this.mainIngredient = mainIngredient;
    }

    public String getName() {
        return name;
    }

    public String getSauce() {
        return sauce;
    }

    public String getMainIngredient() {
        return mainIngredient;
    }

    public void prepare() {
        shapeDough();
        System.out.println("Preparing " + name + " with " + sauce + " and " + mainIngredient);
    }

    public abstract void shapeDough();

    public void bake() {
        System.out.println("Baking " + name);
    }

    public void cut() {
        System.out.println("Cutting " + name);
    }

    public void box() {
        System.out.println("Boxing " + name);
    }
}
