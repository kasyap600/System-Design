package SingletonPattern;


/*
The problem: Logger system
Imagine you're building an application with multiple services:
- UserService
- PaymentService
- OrderService
All these services need to write logs.

Should every service create its own Logger object?

Not necessarily. We may want one shared Logger instance throughout the application.
That's where Singleton Pattern comes in.

Definition: Singleton Pattern ensures that a class has only one instance and provides a global access point to that instance.
*/


class Logger{
    public void log(String message){
        System.out.println("Log: "+message);
    }
}


public class withoutSingleton {
    public static void main(String[] args) {
        Logger l1=new Logger();
        Logger l2=new Logger();
        l1.log("User logged in");
        l2.log("Payment successful");
        Logger l3=new Logger();
        l3.log("Order placed");        
        System.out.println(l1 == l2);
    }

}


/*
What's the problem?
- Every new Logger() creates a separate object.
- Multiple instances exist.
- Shared configuration or state can become inconsistent.
- We cannot guarantee that the application uses only one Logger instance.
If our requirement is to have exactly one shared Logger, this implementation doesn't satisfy it.
*/