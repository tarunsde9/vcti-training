package Decorator;

public class FilterCoffee implements Coffee {
    @Override
    public int cost() {
        return 15;
    }

    @Override
    public String description() {
        return "FilterCoffee Description.";
    }
}
