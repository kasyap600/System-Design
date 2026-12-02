package AdapterPattern;

// This code demonstrates the Adapter Pattern without using an adapter. It shows how different payment methods can be integrated into a single checkout process, 
// but it lacks the flexibility and scalability that an adapter would provide.
interface PaymentProcessor {
    void pay(int amount);
}
// PayPal class has a different method signature for making payments
class PayPal {
    void makePayment(double amount) {
        System.out.println("PayPal payment: " + amount);
    }
}

class UPIPayment implements PaymentProcessor {
    @Override
    public void pay(int amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class OrderService {
    // This method handles the checkout process for different payment types. 
    // It directly checks the payment type and calls the appropriate method, which can lead to code duplication and reduced maintainability.
    public void checkout(String paymentType, int amount) {

        if (paymentType.equals("UPI")) {
            PaymentProcessor processor = new UPIPayment();
            processor.pay(amount);
        }
        else if (paymentType.equals("PAYPAL")) {
            // Directly use PayPal's different method
            PayPal paypal = new PayPal();
            paypal.makePayment(amount);
        }
    }
}

class withoutAdapter {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.checkout("UPI", 100);
        orderService.checkout("PAYPAL", 200);
    }
}
