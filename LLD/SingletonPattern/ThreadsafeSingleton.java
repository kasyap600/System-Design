package SingletonPattern;



// 1. Synchronized Method
//One simple way to make lazy initialization thread-safe is to use synchronized.
class ThreadSafeLogger {

    private static ThreadSafeLogger instance;

    private ThreadSafeLogger() {
    }

    public static synchronized ThreadSafeLogger getInstance() {
        if (instance == null) {
            instance = new ThreadSafeLogger();
        }
        return instance;
    }
    public void log(String message){
        System.out.println("Log: " + message);
    }
}

// 2. Double-Checked Locking
class Singleton {
    // Volatile object declaration
    private static volatile Singleton instance;

    // Private constructor
    private Singleton() {}

    // Thread-safe method using double-checked locking
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}


public class ThreadsafeSingleton {
    public static void main(String[] args) {
        ThreadSafeLogger logger1 = ThreadSafeLogger.getInstance();
        ThreadSafeLogger logger2 = ThreadSafeLogger.getInstance();

        logger1.log("User logged in");
        logger2.log("Payment successful");

        System.out.println(logger1 == logger2);

    }   
}
