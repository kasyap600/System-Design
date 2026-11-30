package DecoratorPattern;

/*
With Decorator Pattern
Instead of creating a class for every combination, we start with a basic coffee and wrap it with decorators for each additional feature.

The key idea:
An object can be wrapped by another object that adds functionality while maintaining the same interface.

Structure
- Component: Common interface for the base object and decorators.
- Concrete Component: The original object, such as Simple Coffee.
- Decorator: Base wrapper that holds another Component.
- Concrete Decorators: Add specific functionality, such as Milk, Sugar, or Cream.

 */


// Component: common interface for coffee and all decorators
interface Coffee {
    int cost();
    String description();
}

// Concrete Component: basic coffee
class SimpleCoffee implements Coffee
{
    @Override 
    public  int cost(){
        return 100;
    }

    @Override 
    public String description(){
        return "Simple Coffee";
    }
}


// Base Decorator: wraps another Coffee object
abstract class CoffeeDecorator implements Coffee{
     // The coffee being wrapped
    protected  Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// Concrete Decorator: adds Milk
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee){
        super(coffee);
    }

    @Override 
    public int cost(){
        return coffee.cost()+20;
    }

    @Override 
    public String description(){
        return coffee.description() + " + Milk";
    }

}

// Concrete Decorator: adds Sugar
class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public int cost() {
        return coffee.cost() + 10;
    }

    @Override
    public String description() {
        return coffee.description() + " + Sugar";
    }
}

// Concrete Decorator: adds Cream
class CreamDecorator extends CoffeeDecorator {

    public CreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public int cost() {
        return coffee.cost() + 30;
    }

    @Override
    public String description() {
        return coffee.description() + " + Cream";
    }
}


class withDecorator {
    public static void main(String[] args){
        // Start with basic coffee
        Coffee coffee = new SimpleCoffee();
        // Wrap the coffee with Milk
        coffee = new MilkDecorator(coffee);
        // Add Sugar on top of Milk
        coffee = new SugarDecorator(coffee);
        // Add Cream
        coffee = new CreamDecorator(coffee);
        System.out.println(coffee.description());
        System.out.println("Total cost: ₹" + coffee.cost());
    }
}


/*  
Without Decorator	            vs                With Decorator
Separate class for every combination	        Separate class for each add-on
Class explosion	                                Flexible combinations
Difficult to maintain	                        Easier to extend
Combinations fixed in classes           	    Combinations created dynamically
Modifying combinations requires more classes	Wrap objects at runtime

Real-world examples
- Coffee: Milk, Sugar, Cream
- Pizza: Cheese, Olives, Mushrooms
- Streams: Buffered stream, compression, encryption
- UI: Add borders, scrolling, shadows to components
- Logging: Add timestamps, formatting, filtering
- API middleware: Add authentication, logging, rate limiting

When to use Decorator
Use it when:
- You want to add functionality dynamically at runtime.
- You want to avoid creating subclasses for every combination.
- You want to extend an object without modifying its original class.
- Multiple features can be combined independently.
 */