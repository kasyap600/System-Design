package LLD.FactoryPattern;


// Common interface for all notification types
interface Notification {
    void send(String message);
}

// Concrete Products
// Concrete implementation for Email notifications
class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}
// Concrete implementation for SMS notifications
class SMSNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}
// Concrete implementation for Push notifications
class WhatsAppNotification implements Notification {
    public void send(String message) {
        System.out.println("WhatsApp: " + message);
    }
}

// Factory
// Factory class responsible for creating notification objects

class NotificationFactory {
    // Returns the appropriate notification object based on the type
    public static Notification createNotification(String type) {

        if (type.equalsIgnoreCase("email")) {
            return new EmailNotification();
        }
        else if (type.equalsIgnoreCase("sms")) {
            return new SMSNotification();
        }
        else if (type.equalsIgnoreCase("whatsapp")) {
            return new WhatsAppNotification();
        }
        // Handle unsupported notification types
        throw new IllegalArgumentException("Invalid type");
    }
}

// Client

class OrderService {

    public void notifyUser(String type, String message) {
        // Client asks the Factory to create an Email notification
        // Client does not directly instantiate EmailNotification
        Notification notification =
            NotificationFactory.createNotification(type);
        // Send the notification
        notification.send(message);
    }
}



class WithFactory {
    public static void main(String[] args) {
        OrderService service = new OrderService();

        service.notifyUser("email", "Order placed!");
        service.notifyUser("sms", "Order shipped!");
    }
}
