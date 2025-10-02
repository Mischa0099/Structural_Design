import java.util.Scanner;

interface Coffee {
    String getDescription();
    double cost();
}

class BasicCoffee implements Coffee {
    public String getDescription() { return "Basic Coffee"; }
    public double cost() { return 5.0; }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee) { this.coffee = coffee; }
    public String getDescription() { return coffee.getDescription(); }
    public double cost() { return coffee.cost(); }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + ", Milk"; }
    public double cost() { return coffee.cost() + 2.0; }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + ", Sugar"; }
    public double cost() { return coffee.cost() + 1.0; }
}

class VanillaDecorator extends CoffeeDecorator {
    public VanillaDecorator(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + ", Vanilla"; }
    public double cost() { return coffee.cost() + 3.0; }
}

public class Decorator_Coffee_Add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Coffee coffee = new BasicCoffee();
        System.out.println("Enter additions (milk, sugar, vanilla) separated by space, or press Enter for none:");
        String input = sc.nextLine().trim();
        String[] additions = input.isEmpty() ? new String[0] : input.split("\\s+");
        for (String add : additions) {
            if (add.equalsIgnoreCase("milk")) coffee = new MilkDecorator(coffee);
            else if (add.equalsIgnoreCase("sugar")) coffee = new SugarDecorator(coffee);
            else if (add.equalsIgnoreCase("vanilla")) coffee = new VanillaDecorator(coffee);
        }
        System.out.println(coffee.getDescription() + " $" + coffee.cost());
        sc.close();
    }
}
