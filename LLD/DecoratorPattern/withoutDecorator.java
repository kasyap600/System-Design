package DecoratorPattern;

// This is a simple example of the Decorator Pattern without using the actual pattern.
class UndecoratedCoffee {
    public int cost() {
        return 100;
    }
}
// Additional classes for different coffee variations
class CoffeeWithMilk {
    public int cost() {
        return 120;
    }
}

class CoffeeWithSugar {
    public int cost() {
        return 110;
    }
}

class CoffeeWithMilkAndSugar {
    public int cost() {
        return 130;
    }
}

class CoffeeWithMilkSugarAndCream {
    public int cost() {
        return 160;
    }
}

// Without using Decorator Pattern
public class withoutDecorator {
    public static void main(String[] args) {
        UndecoratedCoffee coffee = new UndecoratedCoffee();
        System.out.println("Cost of Coffee: " + coffee.cost());

        CoffeeWithMilk coffeeWithMilk = new CoffeeWithMilk();
        System.out.println("Cost of Coffee with Milk: " + coffeeWithMilk.cost());

        CoffeeWithSugar coffeeWithSugar = new CoffeeWithSugar();
        System.out.println("Cost of Coffee with Sugar: " + coffeeWithSugar.cost());

        CoffeeWithMilkAndSugar coffeeWithMilkAndSugar = new CoffeeWithMilkAndSugar();
        System.out.println("Cost of Coffee with Milk and Sugar: " + coffeeWithMilkAndSugar.cost());

        CoffeeWithMilkSugarAndCream coffeeWithMilkSugarAndCream = new CoffeeWithMilkSugarAndCream();
        System.out.println("Cost of Coffee with Milk, Sugar, and Cream: " + coffeeWithMilkSugarAndCream.cost());
    }
}


/*
What's the problem?
As we add more ingredients, the number of combinations grows.

For example:
- Coffee
- Coffee + Milk
- Coffee + Sugar
- Coffee + Cream
- Coffee + Milk + Sugar
- Coffee + Milk + Cream
- Coffee + Sugar + Cream
- Coffee + Milk + Sugar + Cream
We end up creating a class for each combination. This leads to class explosion.

 */