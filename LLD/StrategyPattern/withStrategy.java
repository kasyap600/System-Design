
// Implement Strategy Pattern step by step
// 1: Create a common interface
interface PaymentStrategy {
    void pay(int amount);
}

// 2: Create concrete implementations of the interface
class UpiPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paying through UPI: " + amount);
    }
}

class CardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paying through CARD: " + amount);
    }
}

class PaypalPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paying through PAYPAL: " + amount);
    }
}

// 3: Create a context class that uses the strategy
class PaymentService {
    private PaymentStrategy strategy;

    public PaymentService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void pay(int amount) {
        if (strategy == null) {
            throw new IllegalStateException("Payment strategy not set");
        }
        strategy.pay(amount);
    }
}


// 4: Use the context class with different strategies
public class withStrategy {
    public static void main(String[] args) {
        PaymentService service = new PaymentService(new UpiPayment());
        service.pay(1000);

        service = new PaymentService(new CardPayment());
        service.pay(2000);

        service = new PaymentService(new PaypalPayment());
        service.pay(3000);
    }
}


/*
When should you use Strategy Pattern?
Look for these clues in an LLD problem:
- Multiple ways of performing the same task.
- Different algorithms need to be interchangeable.
- Too many if-else or switch conditions for selecting behaviour.
- You want to add new behaviours without modifying the existing context class.


Three main components
1. Strategy Interface
2. Concrete Strategies
3. Context Class


Real-world examples
- Payment methods
- Route calculation
- Pricing algorithms
- Sorting algorithms
Key principle: Favor composition over inheritance.
Design principle: Open/Closed Principle (OCP). New strategies can be added without modifying the context.
 */