package SingletonPattern;

//Definition: Singleton Pattern ensures that a class has only one instance and provides a global access point to that instance.
/*
The idea is simple:
1. Make the constructor private so other classes cannot create objects directly.
2. Create a static instance inside the class.
3. Provide a public static method to access that instance.
*/
//A. Eager initialization - creates object once when the class is loaded
class EagerLogger{
    // Create a single instance of Logger
    private static final EagerLogger instance = new EagerLogger();

    // Private constructor prevents object creation from outside
    private EagerLogger(){

    }

    // Global access point to the single Logger instance
    public static EagerLogger getInstance(){
        return instance;
    }
    // Logger functionality
    public  void log(String message){
        System.out.println("Log: "+message);
    }
    
}


public class withEagerSingleton {
    public static void main(String[] args) {

        EagerLogger logger1 = EagerLogger.getInstance();
        EagerLogger logger2 = EagerLogger.getInstance();
        EagerLogger logger3 = EagerLogger.getInstance();

        logger1.log("User logged in");
        logger2.log("Payment successful");
        logger3.log("Order placed");

        System.out.println(logger1 == logger2);
        System.out.println(logger3 == logger2);

    }
}
