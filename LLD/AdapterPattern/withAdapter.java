package AdapterPattern;

// Interface expected by our application
interface PaymentProcessor {
    void pay(int amount);
}

// Our existing UPI payment implementation
class UPIPayment implements PaymentProcessor {
    @Override
    public void pay(int amount) {
        System.out.println("UPI payment: ₹" + amount);
    }
}

// Third-party PayPal SDK
// We cannot modify this class
class PayPal {
    public void makePayment(double amount) {
        System.out.println("PayPal payment: ₹" + amount);
    }
}

// Adapter makes PayPal compatible with our PaymentProcessor interface
class PayPalAdapter implements PaymentProcessor {
    private PayPal paypal;
    public PayPalAdapter(PayPal paypal) {
        this.paypal = paypal;
    }
    @Override
    public void pay(int amount) {
        // Translate our application's method call
        // into the method expected by PayPal
        paypal.makePayment((double) amount);
    }
}


public class withAdapter {
    public static void main(String[] args) {
        // Existing UPI implementation
        PaymentProcessor upi = new UPIPayment();
        upi.pay(1000);
        // Third-party PayPal integration through Adapter
        PayPal paypal = new PayPal();
        PaymentProcessor paypalAdapter =new PayPalAdapter(paypal);
        paypalAdapter.pay(2000);
    }
}


/*
Without Adapter	                            With Adapter
Client handles incompatible APIs	Adapter handles incompatibility
Client knows third-party details	Client uses a common interface
More conditional logic	            Cleaner integration
Difficult to add integrations	    Easier to integrate new APIs


Real-world examples
- Integrating Stripe, PayPal or Razorpay into one payment interface.
- Integrating legacy APIs with modern applications.
- Converting XML responses into the JSON format expected by your application.
- Using different cloud storage providers through a common interface.
- Connecting incompatible logging libraries.

When to use Adapter?
Use it when:
- Two interfaces are incompatible.
- You want to integrate a third-party library.
- You cannot modify existing legacy code.
- You want different implementations to work through one common interface.


Adapter Pattern converts the interface of an existing class into another interface that the client expects.
 */