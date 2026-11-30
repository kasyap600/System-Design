

package DecoratorPattern.Practice_Problem;

interface Pizza {
    int cost();
    String description();
}

class PlainPizza implements Pizza {

    @Override 
    public  int cost(){
        return 100;
    }
    @Override 
    public  String description() {
        return " Plain Pizza";
    }
}


abstract class PizzaDecorator implements Pizza
{   
    protected Pizza pizza;
    public  PizzaDecorator (Pizza pizza){
        this.pizza=pizza;
    }
}

class CheeseDecorator extends PizzaDecorator {
    public CheeseDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public int cost(){
        return pizza.cost() + 30;
    }


    @Override 
    public String description() {
        return "Pizza with cheese";
    } 
}

class OlivesDecorator extends PizzaDecorator {
    public OlivesDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public int cost(){
        return pizza.cost() + 20;
    }


    @Override 
    public String description() {
        return "Pizza with Olives";
    } 
}


class MushroomDecorator extends PizzaDecorator {
    public MushroomDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public int cost(){
        return pizza.cost() + 35;
    }


    @Override 
    public String description() {
        return "Pizza with Mushrooms";
    } 
}



class SauceDecorator extends PizzaDecorator {
    public SauceDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public int cost(){
        return pizza.cost() + 40;
    }


    @Override 
    public String description() {
        return "Pizza with Extra Sauce";
    } 
}



class Main{
    public static void main(String[] args) {
        Pizza pizza = new PlainPizza();
        System.out.println(pizza.description());
        System.out.println("Total cost: ₹" + pizza.cost());

        pizza=new CheeseDecorator(pizza);

        pizza=new OlivesDecorator(pizza);
        System.out.println(pizza.description());
        System.out.println("Total cost: ₹" + pizza.cost());

        pizza=new MushroomDecorator(pizza);
        System.out.println(pizza.description());
        System.out.println("Total cost: ₹" + pizza.cost());


        pizza=new SauceDecorator(pizza);
        System.out.println(pizza.description());
        System.out.println("Total cost: ₹" + pizza.cost());

    }
}