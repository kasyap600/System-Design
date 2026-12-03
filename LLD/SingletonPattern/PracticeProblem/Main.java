package SingletonPattern.PracticeProblem;


/*
Your practice problem 🧑‍💻
Configuration Manager
Imagine you're building an application that needs a central configuration manager.

Multiple services should access the same configuration object.
Requirements
1. Create a ConfigurationManager class.
2. Ensure only one instance can be created.
3. Make its constructor private.
4. Create a static getInstance() method.
5. Store configuration values such as:
   - Application name
   - Database URL
   - Environment (DEV / TEST / PROD)
6. Create two different services that access the configuration manager.
7. Verify that both services receive the same instance.
*/


class ConfigurationManager {

    // Single instance created during class loading
    private static final ConfigurationManager instance =new ConfigurationManager();

    // Configuration properties
    private String appName;
    private String databaseUrl;
    private String environment;
    // Private constructor
    private ConfigurationManager() {

        appName = "MyApplication";
        databaseUrl = "jdbc:mysql://localhost:3306/mydb";
        environment = "PROD";
    }
    // Global access point
    public static ConfigurationManager getInstance() {
        return instance;
    }
    // Getter methods
    public String getAppName() {
        return appName;
    }
    public String getDatabaseUrl() {
        return databaseUrl;
    }
    public String getEnvironment() {
        return environment;
    }
}
class UserService {

    // Access the shared ConfigurationManager instance
    private ConfigurationManager config =ConfigurationManager.getInstance();

    public void displayConfiguration() {
        System.out.println("UserService Configuration");
        System.out.println("Application: " + config.getAppName());
        System.out.println("Environment: " + config.getEnvironment());
        System.out.println("Database: " + config.getDatabaseUrl());
    }
}

class OrderService {
    // Access the same ConfigurationManager instance
    private ConfigurationManager config =ConfigurationManager.getInstance();

    public void displayConfiguration() {
        System.out.println("\nOrderService Configuration");
        System.out.println("Application: " + config.getAppName());
        System.out.println("Environment: " + config.getEnvironment());
        System.out.println("Database: " + config.getDatabaseUrl());
    }
}

public class Main {
    public static void main(String[] args) {
        // Create two services
        UserService userService = new UserService();
        OrderService orderService = new OrderService();

        // Both services access the same configuration
        userService.displayConfiguration();
        orderService.displayConfiguration();

        // Verify both services access the same instance
        ConfigurationManager config1 =ConfigurationManager.getInstance();
        ConfigurationManager config2 =ConfigurationManager.getInstance();

        System.out.println("\nSame instance: " + (config1 == config2));
    }
}

//Important LLD takeaway: Both services have separate service objects, but they share the same ConfigurationManager object.