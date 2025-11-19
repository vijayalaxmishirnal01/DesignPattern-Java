package decoratorpattern;

public class DecoratorDemo {
    public static void main(String[] args) {

        System.out.println("=== Decorator Pattern Output ===");

        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " = ₹" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " = ₹" + coffee.getCost());

        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " = ₹" + coffee.getCost());
    }
}
