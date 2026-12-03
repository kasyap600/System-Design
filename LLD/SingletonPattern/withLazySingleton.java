package SingletonPattern;



//Lazy initialization - creates only when requested

class LazyLogger{
    private static LazyLogger instance;
    private LazyLogger(){}
    public static LazyLogger getInstance(){
        if(instance==null){
            instance=new LazyLogger();
        }
        return instance;
    }
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}


public class withLazySingleton {
    public static void main(String[] args) {
        LazyLogger logger1 = LazyLogger.getInstance();
        LazyLogger logger2 = LazyLogger.getInstance();
        LazyLogger logger3 = LazyLogger.getInstance();

        logger1.log("User logged in");
        logger2.log("Payment successful");
        logger3.log("Order placed");

        System.out.println(logger1 == logger2);
        System.out.println(logger3 == logger2);
    }
}


/*
Advantage:
- Instance is created only when needed.

Disadvantage:
- This implementation is not thread-safe. Two threads could create separate instances simultaneously.
*/