package Decorator;

public class CoffeeShopApplication {
    public static void main(String[] args) {
        Coffee coffee1 = new MilkDecorator(new FilterCoffee());
        System.out.println("The cost: " + coffee1.cost());
        System.out.println(coffee1.description());

        Coffee coffee2 = new MilkDecorator(new CaramelDecorator(new StrongCoffee()));
        System.out.println("The cost: " + coffee2.cost());
        System.out.println(coffee2.description());
    }
}
