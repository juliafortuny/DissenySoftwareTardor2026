package main.java.pizzastorefactorymethod1;

public abstract class Pizza {
    private final String name;
    private final String mainIngredient;

    public Pizza(String name, String mainIngredient) {
        this.name = name;
        this.mainIngredient = mainIngredient;
    }

    public String getName() {
        return name;
    }

    public String getMainIngredient() {
        return mainIngredient;
    }

    public void prepare() {
        System.out.println("Preparing " + name + " with " + mainIngredient);
    }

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
