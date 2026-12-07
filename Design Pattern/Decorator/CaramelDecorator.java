package Decorator;

public class CaramelDecorator extends CoffeeDecorator {
    private Coffee coffee;
    public CaramelDecorator(Coffee coffee) {
        super(coffee);
        this.coffee = coffee;
    }

    @Override
    public int cost() {
        return 10 + coffee.cost();
    }

    @Override
    public String description() {
        return coffee.description() + " & this is caramel decorator.";
    }
}
