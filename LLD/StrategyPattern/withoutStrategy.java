/*
The Strategy Pattern is a behavioral design pattern that allows us 
to define multiple algorithms for performing a task and switch between them 
without changing the class that uses those algorithms.
In simple words:
Imagine you have multiple ways to perform the same operation. 
Instead of writing all the logic inside one class using if-else, 
you create separate classes for each approach.
The main idea:
Encapsulate behaviours separately and make them interchangeable. 
*/

class PaymentService{
    public void Pay(String paymenttype, double amount){
        if(paymenttype.equals("UPI")){
            System.out.println("Paying through UPI: " + amount);
        }
        else if(paymenttype.equals("CARD")){
            System.out.println("Paying through CARD: " + amount);
        }
        else if(paymenttype.equals("PAYPAL")){
            System.out.println("Paying through PAYPAL: " + amount);
        }
    }
}
class withoutStrategy{
    public static void main(String[] args){
            PaymentService service = new PaymentService();
            service.Pay("UPI", 1000);
            service.Pay("CARD", 2000);
    }
}

/*
What's wrong with this approach?
1. Every time you add a new payment method, you modify PaymentService.
2. The class keeps growing with more conditions.
3. Testing individual payment methods becomes harder.
4. The payment service is tightly coupled to every payment implementation.
Imagine adding 10 more payment methods. Your PaymentService becomes difficult to maintain
 */