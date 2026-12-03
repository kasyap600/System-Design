package SingletonPattern;
//Uses a static inner helper class to create the instance lazily and safely.
// After java 5+


class Logger {
    private Logger() {
    }

    private static class SingletonHelper {
        private static final Logger INSTANCE = new Logger();
    }

    public static Logger getInstance() {
        return SingletonHelper.INSTANCE;
    }
}





public class BillPughSingleton {
    public static void main(String[] args) {
        
    }
}
