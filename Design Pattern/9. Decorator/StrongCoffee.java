package Decorator;

public class StrongCoffee implements Coffee {
    @Override
    public int cost() {
        return 15;
    }

    @Override
    public String description() {
        return "StrongCoffee Description.";
    }
}
