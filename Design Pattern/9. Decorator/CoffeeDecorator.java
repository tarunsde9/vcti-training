package Decorator;

public abstract class CoffeeDecorator implements Coffee {
    private Coffee coffee;
    CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}
