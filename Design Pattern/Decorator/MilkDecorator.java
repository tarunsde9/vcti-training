package Decorator;

public class MilkDecorator extends CoffeeDecorator {
    private Coffee coffee;
    public MilkDecorator(Coffee coffee) {
        super(coffee);
        this.coffee = coffee;
    }

    @Override
    public int cost() {
        return 5 + coffee.cost();
    }

    @Override
    public String description() {
        return coffee.description() + " & this is milk decorator.";
    }
}
